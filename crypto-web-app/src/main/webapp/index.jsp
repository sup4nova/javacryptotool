<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>AES Encryption & Decryption</title>

    <!-- Bootstrap CSS for styling -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <!-- Vue.js for reactivity -->
    <script src="https://cdn.jsdelivr.net/npm/vue@2.6.14/dist/vue.js"></script>
    
    <!-- CryptoJS for AES encryption and decryption -->
    <script src="https://cdn.jsdelivr.net/npm/crypto-js@4.1.1/core.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/crypto-js@4.1.1/aes.js"></script>
</head>
<body>
    <div id="app" class="container mt-5">
        <h2 class="text-center mb-4">AES Encryption & Decryption</h2>

        <div class="row">
            <!-- Encryption Section -->
            <div class="col-md-6">
                <div class="card">
                    <div class="card-body">
                        <h5 class="card-title">Encrypt</h5>
                        <form @submit.prevent="encryptText">
                            <div class="mb-3">
                                <label for="plainText" class="form-label">Plain Text</label>
                                <input class="form-control" name="plainText" v-model="cipherText" rows="4"></input>
                            </div>
                            <div class="mb-3">
                                <label for="encryptionKey" class="form-label">Encryption Key</label>
                                <input type="text" name="encryptionKey" class="form-control" v-model="decryptionKey">
                            </div>
                            <button type="submit" name="action" value="Encrypt" class="btn btn-primary">Encrypt</button>
                        </form>
                        <hr>
                        <h5 class="card-title">Encrypted Text</h5>
                        <textarea class="form-control" v-model="encryptedText" rows="4" readonly></textarea>
                    </div>
                </div>
            </div>

            <!-- Decryption Section -->
            <div class="col-md-6">
                <div class="card">
                    <div class="card-body">
                        <h5 class="card-title">Decrypt</h5>
                        <form @submit.prevent="decryptText">
                            <div class="mb-3">
                                <label for="cipherText" class="form-label">Cipher Text</label>
                                <input class="form-control" name="plainText" v-model="cipherText" rows="4"></input>
                            </div>
                            <div class="mb-3">
                                <label for="decryptionKey" class="form-label">Decryption Key</label>
                                <input type="text" name="encryptionKey" class="form-control" v-model="decryptionKey">
                            </div>
                            <button type="submit" name="action" value="Decrypt" class="btn btn-primary">Decrypt</button>
                        </form>
                        <hr>
                        <h5 class="card-title">Decrypted Text</h5>
                        <textarea class="form-control" v-model="decryptedText" rows="4" readonly></textarea>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS and Popper.js for Bootstrap components -->
    <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.min.js"></script>

    <script>
        new Vue({
            el: '#app',
            data: {
                plainText: '',
                encryptionKey: '',
                encryptedText: '',
                cipherText: '',
                decryptionKey: '',
                decryptedText: ''
            },
            methods: {
                encryptText() {
                    if (this.plainText && this.encryptionKey) {
                        this.encryptedText = CryptoJS.AES.encrypt(this.plainText, this.encryptionKey).toString();
                    } else {
                        alert('Please enter both plain text and encryption key.');
                    }
                },
                decryptText() {
                    if (this.cipherText && this.decryptionKey) {
                        const bytes = CryptoJS.AES.decrypt(this.cipherText, this.decryptionKey);
                        this.decryptedText = bytes.toString(CryptoJS.enc.Utf8);
                    } else {
                        alert('Please enter both cipher text and decryption key.');
                    }
                }
            }
        });
    </script>
</body>
</html>
