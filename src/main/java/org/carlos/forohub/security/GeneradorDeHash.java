package org.carlos.forohub.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneradorDeHash {
    public static void main(String[] args) {
        System.out.println(new BCryptPasswordEncoder().encode("123456"));
    }
}