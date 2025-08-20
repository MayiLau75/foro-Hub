package com.example.forohub.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneradorDeHash {
    public static void main(String[] args) {
        var encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("torres321");
        System.out.println(hash);
    }
}