package com.myappp.jwt;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class HmacExample {
    public static void main(String[] args) throws Exception {
        String secret = "1234567"; // your secret key
        String message = "welcome admin";

        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secretKey = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
        sha256_HMAC.init(secretKey);

        byte[] hashBytes = sha256_HMAC.doFinal(message.getBytes());
        String hash = Base64.getEncoder().encodeToString(hashBytes); // or use Hex if you prefer

        System.out.println("HMAC-SHA256: " + hash);
    }
}
