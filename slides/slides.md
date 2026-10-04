---
theme: default
title: Crypto Tool — Chiffrement AES
info: |
  ## Crypto Tool
  Application web de chiffrement symétrique (AES) — servlet Java + interface client extensible.
class: text-center
highlighter: shiki
lineNumbers: false
drawings:
  persist: false
transition: slide-left
mdc: true
fonts:
  sans: Inter
  mono: JetBrains Mono
---

<div class="brand-hero">
  <div class="brand-lockup">
    <div class="lock-badge">
      <svg viewBox="0 0 64 64" fill="none">
        <rect x="18" y="29" width="28" height="22" rx="5" fill="currentColor"/>
        <path d="M23 30V24a9 9 0 0 1 18 0v6" stroke="currentColor" stroke-width="4" stroke-linecap="round" fill="none"/>
        <circle cx="32" cy="38" r="3.4" fill="#0d1f16"/>
        <rect x="30.6" y="39.5" width="2.8" height="7" rx="1.4" fill="#0d1f16"/>
      </svg>
    </div>
    <div class="eyebrow">CHIFFREMENT SYMÉTRIQUE · JAVA EE</div>
    <h1>Crypto Tool</h1>
    <p class="subtitle">Une application web de chiffrement <strong>AES</strong>,<br/>pensée pour évoluer vers d'autres algorithmes.</p>
  </div>
</div>

<div class="hero-foot">
  <span>Presse <kbd>Espace</kbd> pour commencer</span>
</div>

<!--
Présentation du projet Crypto Tool : un outil de chiffrement/déchiffrement AES
avec un backend Java (servlet) et une interface web extensible.
-->

---
layout: default
---

# Le problème

<div class="two-col">
<div>

Échanger des données sensibles en clair, c'est les exposer.

Il faut un moyen **simple** de :

<v-clicks>

- **Chiffrer** un message avec une clé secrète
- **Déchiffrer** ce message côté destinataire
- Garder une interface **claire** pour des non-cryptographes
- Pouvoir **ajouter de nouveaux algorithmes** sans tout réécrire

</v-clicks>

</div>
<div>

<div class="stat-card">
  <div class="stat-row"><span class="k">Algorithme</span><span class="v">AES · 128 bits</span></div>
  <div class="stat-row"><span class="k">Mode</span><span class="v">Symétrique</span></div>
  <div class="stat-row"><span class="k">Backend</span><span class="v">Servlet Java</span></div>
  <div class="stat-row"><span class="k">Client</span><span class="v">HTML · CSS · JS</span></div>
  <div class="stat-row"><span class="k">Extensible</span><span class="v accent">Oui ✓</span></div>
</div>

</div>
</div>

---
layout: default
---

# Qu'est-ce que l'AES ?

<div class="lead">Advanced Encryption Standard — le standard de chiffrement symétrique le plus répandu.</div>

<div class="feature-grid">
  <div class="feature">
    <div class="feature-ico">🔑</div>
    <h3>Une seule clé</h3>
    <p>La même clé secrète chiffre <em>et</em> déchiffre. D'où le terme « symétrique ».</p>
  </div>
  <div class="feature">
    <div class="feature-ico">📦</div>
    <h3>Par blocs</h3>
    <p>Le texte est traité par blocs de 128 bits, transformés en plusieurs tours.</p>
  </div>
  <div class="feature">
    <div class="feature-ico">⚡</div>
    <h3>Rapide & robuste</h3>
    <p>Accéléré matériellement, adopté mondialement, aucune faille pratique connue.</p>
  </div>
</div>

<div class="flow-strip">
  <span class="node">Texte clair</span>
  <span class="arrow">+ clé →</span>
  <span class="node accent">AES</span>
  <span class="arrow">→</span>
  <span class="node">Texte chiffré <span class="mono-tag">base64</span></span>
</div>

---
layout: default
---

# Architecture

<div class="arch">
  <div class="arch-col">
    <div class="arch-label">CLIENT</div>
    <div class="arch-box">
      <strong>Interface web</strong>
      <span>HTML · CSS · JS</span>
      <span class="muted">Saisie, validation, affichage</span>
    </div>
  </div>

  <div class="arch-link">
    <span class="mono-tag">HTTP POST</span>
    <div class="line"></div>
    <span class="muted">action · text · key</span>
  </div>

  <div class="arch-col">
    <div class="arch-label">SERVEUR</div>
    <div class="arch-box accent">
      <strong>Servlet Java</strong>
      <span>javax.crypto</span>
      <span class="muted">Cipher · SecretKeySpec</span>
    </div>
  </div>
</div>

<div class="arch-note">
Le client ne connaît rien de la cryptographie : il envoie <span class="mono-tag">action=Encrypt</span> ou <span class="mono-tag">action=Decrypt</span> et récupère le résultat. Toute la logique vit dans le servlet — <strong>facile à faire évoluer</strong>.
</div>

---
layout: default
---

# Le cœur — côté serveur

```java
// Servlet.java — extrait
Cipher cipher = Cipher.getInstance("AES");
SecretKeySpec secretKey =
    new SecretKeySpec(key.getBytes(), "AES");

if ("Encrypt".equals(action)) {
    cipher.init(Cipher.ENCRYPT_MODE, secretKey);
    byte[] encrypted = cipher.doFinal(plainText.getBytes());
    out.print(Base64.getEncoder().encodeToString(encrypted));
} else {
    cipher.init(Cipher.DECRYPT_MODE, secretKey);
    byte[] decoded = Base64.getDecoder().decode(cipherText);
    out.print(new String(cipher.doFinal(decoded)));
}
```

<div class="code-caption">La clé de 16 caractères (128 bits) est passée telle quelle à <span class="mono-tag">SecretKeySpec</span>. Le résultat chiffré est encodé en <strong>Base64</strong> pour transiter en texte.</div>

---
layout: default
---

# L'interface

<div class="two-col ui-col">
<div>

Deux panneaux symétriques, **Chiffrement** et **Déchiffrement**.

<v-clicks>

- Validation **live** de la clé — `12 / 16`
- Générateur de clé aléatoire
- Partage de clé entre panneaux d'un clic
- Copie & envoi du cipher vers le déchiffrement
- Mode **Serveur** (servlet) ou **Local** (WebCrypto) pour tester
- `Ctrl + Enter` pour exécuter · thème clair/sombre auto

</v-clicks>

</div>
<div>

<div class="mock">
  <div class="mock-head">
    <span class="mock-dot"></span>
    <span class="mock-title">Chiffrement</span>
    <span class="mock-pill">OK</span>
  </div>
  <div class="mock-field">Texte clair</div>
  <div class="mock-input">Bonjour le monde</div>
  <div class="mock-field">Clé secrète <span class="mock-hint">16 / 16</span></div>
  <div class="mock-input mono">aF3kL9pQ2sZ7xWvB</div>
  <div class="mock-btn">→ Chiffrer</div>
  <div class="mock-field">Sortie <span class="mock-tag">base64</span></div>
  <div class="mock-out mono">U2FsdGVkX1+9dR2k…</div>
</div>

</div>
</div>

---
layout: default
---

# Conçu pour évoluer

<div class="lead">Ajouter un algorithme = ajouter une entrée dans un registre. Aucun câblage manuel.</div>

```js
const ALGORITHMS = {
  'AES-128': { label: 'AES', badge: '128', keyLength: 16, available: true,
    server: { encryptBody, decryptBody },
    local:  { encrypt, decrypt } },

  'AES-256': { label: 'AES', badge: '256', keyLength: 32, available: true },  // ← à activer
  'DES':     { label: 'DES', badge: '64',  keyLength: 8  },
  'RSA':     { label: 'RSA', badge: '∙',   keyLength: 0  },
};
```

<div class="code-caption">Le sélecteur d'algorithme, les règles de validation de clé et le routage chiffrer/déchiffrer <strong>se génèrent automatiquement</strong> à partir de cet objet.</div>

---
layout: default
---

# Feuille de route

<div class="roadmap">
  <div class="rm-item done">
    <div class="rm-mark">✓</div>
    <div><strong>AES-128</strong><span>Chiffrement symétrique fonctionnel, bout en bout</span></div>
  </div>
  <div class="rm-item done">
    <div class="rm-mark">✓</div>
    <div><strong>Interface extensible</strong><span>Registre d'algorithmes, validation live, modes serveur/local</span></div>
  </div>
  <div class="rm-item next">
    <div class="rm-mark">→</div>
    <div><strong>AES-256 & DES</strong><span>Activer les entrées du registre + implémentation serveur</span></div>
  </div>
  <div class="rm-item">
    <div class="rm-mark">○</div>
    <div><strong>RSA (asymétrique)</strong><span>Paire de clés publique / privée</span></div>
  </div>
  <div class="rm-item">
    <div class="rm-mark">○</div>
    <div><strong>IV aléatoire & GCM</strong><span>Renforcer le mode de chiffrement (authentifié)</span></div>
  </div>
</div>

---
layout: center
class: text-center
---

<div class="closing">
  <div class="lock-badge small">
    <svg viewBox="0 0 64 64" fill="none">
      <rect x="18" y="29" width="28" height="22" rx="5" fill="currentColor"/>
      <path d="M23 30V24a9 9 0 0 1 18 0v6" stroke="currentColor" stroke-width="4" stroke-linecap="round" fill="none"/>
      <circle cx="32" cy="38" r="3.4" fill="#0d1f16"/>
      <rect x="30.6" y="39.5" width="2.8" height="7" rx="1.4" fill="#0d1f16"/>
    </svg>
  </div>
  <h1>Merci</h1>
  <p class="subtitle">Crypto Tool — chiffrer simplement, évoluer sereinement.</p>
  <div class="closing-meta">
    <span class="mono-tag">AES · 128</span>
    <span class="mono-tag">Servlet Java</span>
    <span class="mono-tag">HTML · CSS · JS</span>
  </div>
</div>
