package com;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;

public class Servlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");
        String result = "";

        try {
            if ("Encrypt".equalsIgnoreCase(action)) {
                String plainText = request.getParameter("plainText");
                String key = request.getParameter("key");
                result = encrypt(plainText, key);
            } else if ("Decrypt".equalsIgnoreCase(action)) {
                String cipherText = request.getParameter("cipherText");
                String key = request.getParameter("key");
                result = decrypt(cipherText, key);
            }
        } catch (Exception e) {
            result = "Error: " + e.getMessage();
        }

        // Send the result back as plain text
        response.setContentType("text/plain");
        response.getWriter().write(result);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/plain");
        response.getWriter().write("This servlet only supports POST requests. Please use the POST method.");
    }

    private static final int GCM_IV_LENGTH = 12;   // 96 bits, recommended for GCM
    private static final int GCM_TAG_LENGTH = 128;  // bits

    private String encrypt(String plainText, String key) throws Exception {
        if (key.length() != 16) {
            throw new IllegalArgumentException("Key must be exactly 16 characters.");
        }
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");

        byte[] iv = new byte[GCM_IV_LENGTH];
        new SecureRandom().nextBytes(iv);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH, iv));
        byte[] encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        byte[] ivAndCipherText = new byte[iv.length + encrypted.length];
        System.arraycopy(iv, 0, ivAndCipherText, 0, iv.length);
        System.arraycopy(encrypted, 0, ivAndCipherText, iv.length, encrypted.length);

        return Base64.getEncoder().encodeToString(ivAndCipherText);
    }

    private String decrypt(String cipherText, String key) throws Exception {
        if (key.length() != 16) {
            throw new IllegalArgumentException("Key must be exactly 16 characters.");
        }
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "AES");

        byte[] ivAndCipherText = Base64.getDecoder().decode(cipherText);
        if (ivAndCipherText.length < GCM_IV_LENGTH) {
            throw new IllegalArgumentException("Ciphertext is too short to contain an IV.");
        }
        byte[] iv = Arrays.copyOfRange(ivAndCipherText, 0, GCM_IV_LENGTH);
        byte[] encrypted = Arrays.copyOfRange(ivAndCipherText, GCM_IV_LENGTH, ivAndCipherText.length);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(GCM_TAG_LENGTH, iv));
        return new String(cipher.doFinal(encrypted), StandardCharsets.UTF_8);
    }
}
