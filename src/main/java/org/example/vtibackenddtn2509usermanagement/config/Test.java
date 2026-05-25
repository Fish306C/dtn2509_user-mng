package org.example.vtibackenddtn2509usermanagement.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class Test
{
    public static void main(String[] args) {
        String pass = "1234567";
        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        System.out.println(bCryptPasswordEncoder.encode(pass));
    }
}
