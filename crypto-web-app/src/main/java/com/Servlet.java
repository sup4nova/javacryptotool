package com;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Base64;

//@WebServlet("/Servlet")
public class Servlet extends HttpServlet {

    // Handle POST request
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        String resultText = "";

        if ("Encrypt".equals(action)) {
            // Perform encryption
            String plainText = request.getParameter("plainText");
            String encryptionKey = request.getParameter("encryptionKey");
            String cipherOption = request.getParameter("cipherOptions");
            String paddingScheme = request.getParameter("paddingScheme");
            String keySize = request.getParameter("keySize");
            resultText = encryptText(plainText, encryptionKey, cipherOption, paddingScheme, keySize);
        } else if ("Decrypt".equals(action)) {
            // Perform decryption
            String cipherText = request.getParameter("cipherText");
            String decryptionKey = request.getParameter("decryptionKey");
            resultText = decryptText(cipherText, decryptionKey);
        }

        request.setAttribute("resultText", resultText);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    // Handle GET request
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String resultText = "Please use the form to submit data.";
        request.setAttribute("resultText", resultText);
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    // Encrypt text
    private String encryptText(String plainText, String encryptionKey, String cipherOption, String paddingScheme, String keySize) {
        try {
            // Create SecretKeySpec from the encryption key
            SecretKeySpec keySpec = new SecretKeySpec(encryptionKey.getBytes(), "AES");

            // Create transformation string based on selected options
            String transformation = "AES/" + cipherOption + "/" + paddingScheme;

            // Initialize cipher for encryption
            Cipher cipher = Cipher.getInstance(transformation);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec);

            // Perform encryption and return Base64 encoded result
            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error during encryption";
        }
    }

    // Decrypt text
    private String decryptText(String cipherText, String decryptionKey) {
        try {
            // Create SecretKeySpec from the decryption key
            SecretKeySpec keySpec = new SecretKeySpec(decryptionKey.getBytes(), "AES");

            // Initialize cipher for decryption
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, keySpec);

            // Decode cipherText from Base64 and perform decryption
            byte[] decodedBytes = Base64.getDecoder().decode(cipherText);
            byte[] decryptedBytes = cipher.doFinal(decodedBytes);

            // Convert decrypted bytes to string and return
            return new String(decryptedBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error during decryption";
        }
    }
}
