<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://jakarta.apache.org/taglibs/standard-1.1" %>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>AES Encryption & Decryption</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">

    <script src="https://cdn.jsdelivr.net/npm/crypto-js@4.1.1/core.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/crypto-js@4.1.1/aes.js"></script>

    <style>
        .card {
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="container mt-5">
        <h2 class="text-center mb-4">AES Encryption & Decryption</h2>

        <div class="row">
            <!-- Encryption Section -->
            <div class="col-md-6">
                <div class="card">
                    <div class="card-body">
                        <h5 class="card-title">Encrypt</h5>
                        <form id="encryptForm" action="/crypto-web-app/Servlet" method="POST">
                            <!-- Plain text -->
                            <div class="mb-3">
                                <label for="plainText" class="form-label">Enter your plain text</label>
                                <textarea id="plainText" name="plainText" class="form-control" rows="4"></textarea>
                            </div>
                            <!-- Cipher Options -->
                            <div class="mb-3">
                                <label for="cipherOptions">Choose cipher Option</label>
                                <select id="cipherOptions" name="cipherOptions" class="form-select">
                                    <option value="ECB">ECB</option>
                                    <option value="CBC">CBC</option>
                                    <option value="CFB">CFB</option>
                                    <option value="GCM">GCM</option>
                                </select>
                            </div>
                            <!-- Padding -->
                            <div class="mb-3">
                                <label for="paddingScheme">Choose Padding Scheme</label>
                                <select id="paddingScheme" name="paddingScheme" class="form-select">
                                    <option value="PKCS5Padding">PKCS#5</option>
                                    <option value="ZeroPadding">Zero Padding</option>
                                    <option value="ISO10126Padding">ISO 10126</option>
                                    <option value="None">None</option>
                                </select>
                            </div>
                            <!-- Keysize -->
                            <div class="mb-3">
                                <label for="keySize">Choose Key Size</label>
                                <select id="keySize" name="keySize" class="form-select">
                                    <option value="128">128 bits</option>
                                    <option value="192">192 bits</option>
                                    <option value="256">256 bits</option>
                                </select>
                            </div>
                            <!-- Encryption key -->
                            <div class="mb-3">
                                <label for="encryptionKey" class="form-label">Enter an encryption key</label>
                                <input type="text" id="encryptionKey" name="encryptionKey" class="form-control">
                            </div>
                            <button type="submit" name="action" id="Encrypt" class="btn btn-primary">Encrypt</button>
                        </form>
                        <hr>
                        <!-- Print encrypted text -->
                        <h5 class="card-title">Encrypted Text</h5>
                        <textarea id="encryptedText" class="form-control" rows="4" readonly>
                            ${resultText}
                        </textarea>
                    </div>
                </div>
            </div>

            <!-- Decryption Section -->
            <div class="col-md-6">
                <div class="card">
                    <div class="card-body">
                        <h5 class="card-title">Decrypt</h5>
                        <form id="decryptForm" action="Servlet.java" method="POST">
                            <div class="mb-3">
                                <label for="cipherText" class="form-label">Cipher Text</label>
                                <textarea id="cipherText" name="cipherText" class="form-control" rows="4"></textarea>
                            </div>
                            <div class="mb-3">
                                <label for="decryptionKey" class="form-label">Decryption Key</label>
                                <input type="text" id="decryptionKey" name="decryptionKey" class="form-control">
                            </div>
                            <button type="submit" name="action" id="Decrypt" class="btn btn-primary">Decrypt</button>
                        </form>
                        <hr>
                        <h5 class="card-title">Decrypted Text</h5>
                        <textarea id="decryptedText" class="form-control" rows="4" readonly></textarea>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS and Popper.js for Bootstrap components -->
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.min.js"></script>
</body>
</html>
