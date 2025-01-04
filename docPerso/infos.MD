


Le padding dans le chiffrement est une méthode utilisée pour s'assurer que le texte à chiffrer a une longueur compatible avec l'algorithme de chiffrement. Beaucoup de modes de chiffrement (comme ECB, CBC, etc.) nécessitent que le texte soit un multiple de la taille du bloc (par exemple, 16 octets pour AES). Si le texte n'a pas cette longueur, un remplissage (padding) est ajouté pour compléter.
