package com.jone.backfront.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.github.javafaker.Faker;
import com.jone.backfront.entity.UserEntity;
import com.jone.backfront.repository.UserRepository;

import lombok.RequiredArgsConstructor;

//@Component
//@RequiredArgsConstructor
//public class DataSeeder implements CommandLineRunner{
//	private final UserRepository userRepository;
//
//	@Override
//	public void run(String... args) throws Exception {
//		// TODO Auto-generated method stub
//		Faker faker = new Faker();
//		for(int i = 0; i < 10; i++) {
//		    UserEntity userEntity = new UserEntity();
//			userEntity.setFirstname(faker.name().firstName());
//			userEntity.setEmail(faker.internet().emailAddress());
//			userEntity.setLastname(faker.name().lastName());
//			userEntity.setImage(faker.internet().image());
//			userRepository.save(userEntity);
//		}
//	}
//
//}
