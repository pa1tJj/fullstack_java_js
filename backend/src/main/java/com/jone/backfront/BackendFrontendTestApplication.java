package com.jone.backfront;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendFrontendTestApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendFrontendTestApplication.class, args);
//		SecretKey secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);
//        byte[] encodedKey = secretKey.getEncoded();
//        String encodedKeyBase64 = Base64.getEncoder().encodeToString(encodedKey);
//
//        System.out.println("Secret Key (Base64): " + encodedKeyBase64);

	}

}
