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

@WebServlet ("/Servlet")
public class Servlet extends HttpServlet{
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
            String plainText = request.getParameter("plainText");
            String encryptionKey = request.getParameter("encryptionKey");
            String action = request.getParameter("action");
            if ("Encrypt".equals(action)) {
            System.out.println("Button was pressed!");}





            if ("Decrypt".equals(action)) {
        }



            request.getRequestDispatcher("index.jsp").forward(request,response);
    }
}
