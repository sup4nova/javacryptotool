package com;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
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

    private String encrypt(String plainText, String key) throws Exception {
        if (key.length() != 16) {
            throw new IllegalArgumentException("Key must be exactly 16 characters.");
        }
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encrypted = cipher.doFinal(plainText.getBytes());
        return Base64.getEncoder().encodeToString(encrypted);
    }

    private String decrypt(String cipherText, String key) throws Exception {
        if (key.length() != 16) {
            throw new IllegalArgumentException("Key must be exactly 16 characters.");
        }
        SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decodedBytes = Base64.getDecoder().decode(cipherText);
        return new String(cipher.doFinal(decodedBytes));
    }
}
