package com.example.vulnerable.service;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.Random;

/**
 * Cryptography service with intentional weak crypto vulnerabilities.
 */
public class CryptoService {

    // CWE-321: Hard-Coded Cryptographic Key
    private static final String ENCRYPTION_KEY = "MySecretKey12345";
    private static final String IV = "1234567890123456";

    // CWE-327: Use of Broken Crypto Algorithm (DES)
    public byte[] encryptWithDES(String plaintext) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec("12345678".getBytes(), "DES");
        Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(plaintext.getBytes());
    }

    // CWE-327: ECB mode leaks patterns
    public byte[] encryptWithECB(String plaintext) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(ENCRYPTION_KEY.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec);
        return cipher.doFinal(plaintext.getBytes());
    }

    // CWE-328: Weak Hash (MD5)
    public String hashPasswordMD5(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] hash = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hash);
    }

    // CWE-328: Weak Hash (SHA-1)
    public String hashPasswordSHA1(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        byte[] hash = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hash);
    }

    // CWE-330: Insufficiently Random Values
    public String generateToken() {
        Random random = new Random();
        StringBuilder token = new StringBuilder();
        for (int i = 0; i < 32; i++) {
            token.append((char) (random.nextInt(26) + 'a'));
        }
        return token.toString();
    }

    // CWE-326: Inadequate Encryption Strength (512-bit RSA)
    public byte[] weakRSAEncrypt(String plaintext) throws Exception {
        java.security.KeyPairGenerator keyGen = java.security.KeyPairGenerator.getInstance("RSA");
        keyGen.initialize(512);
        java.security.KeyPair keyPair = keyGen.generateKeyPair();
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, keyPair.getPublic());
        return cipher.doFinal(plaintext.getBytes());
    }

    // CWE-329: Static IV with CBC
    public byte[] encryptWithStaticIV(String plaintext) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(ENCRYPTION_KEY.getBytes(), "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(IV.getBytes());
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);
        return cipher.doFinal(plaintext.getBytes());
    }

    // CWE-759: Hash without Salt
    public String hashWithoutSalt(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hash);
    }
}
