package com;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Base64;

@WebServlet("/Servlet")
public class Servlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get through POST request form datas
        String plainText = request.getParameter("plainText");
        String encryptionKey = request.getParameter("encryptionKey");
        String action = request.getParameter("action");
        String cipherOption = request.getParameter("cipherOptions");
        String paddingScheme = request.getParameter("paddingScheme");
        String keySize = request.getParameter("keySize");
        String resultText = "";

        if (plainText == null || plainText.isEmpty() || encryptionKey == null || encryptionKey.isEmpty()) {
            resultText = "Please enter both plain text and encryption key.";
        } else if ("Encrypt".equals(action)) {
            resultText = encryptText(plainText, encryptionKey, cipherOption, paddingScheme, keySize);
            System.out.println("Button was pressed!");
        }

        request.setAttribute("resultText", resultText);

        // Forward the request and response to the JSP
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    private String encryptText(String plainText, String encryptionKey, String cipherOption, String paddingScheme, String keySize) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(encryptionKey.getBytes(), "AES");

            String transformation = "AES/" + cipherOption + "/" + paddingScheme;

            Cipher cipher = Cipher.getInstance(transformation);

            cipher.init(Cipher.ENCRYPT_MODE, keySpec);

            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
            return Base64.getEncoder().encodeToString(encryptedBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error during encryption";
        }
    }
}
