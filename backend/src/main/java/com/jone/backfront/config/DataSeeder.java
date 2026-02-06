package com.jone.backfront.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.jone.backfront.entity.GenreEntity;
import com.jone.backfront.entity.MovieEntity;
import com.jone.backfront.repository.GenreRepository;
import com.jone.backfront.repository.MovieRepository;
import com.jone.backfront.repository.RoleRepository;
import com.jone.backfront.repository.UserRepository;

import lombok.RequiredArgsConstructor;
//
//@Component
//@RequiredArgsConstructor
//public class DataSeeder implements CommandLineRunner {
//	private final UserRepository userRepository;
//	private final RoleRepository roleRepository;
//	private final MovieRepository movieRepository;
//	private final GenreRepository genreRepository;
//
//	@Override
//	public void run(String... args) throws Exception {
//		GenreEntity g1 = new GenreEntity();
//		g1.setCode("ACTION");
//		g1.setName("Hành động");
//		genreRepository.save(g1);
//
//		GenreEntity g2 = new GenreEntity();
//		g2.setCode("Adventure");
//		g2.setName("Phiêu lưu");
//		genreRepository.save(g2);
//
//		GenreEntity g3 = new GenreEntity();
//		g3.setCode("Fantasy");
//		g3.setName("Gỉa tưởng");
//		genreRepository.save(g3);
//
//		GenreEntity g4 = new GenreEntity();
//		g4.setCode("Sci-Fi");
//		g4.setName("Khoa học viễn tưởng");
//		genreRepository.save(g4);
//
//		GenreEntity g5 = new GenreEntity();
//		g5.setCode("Drama");
//		g5.setName("Chính kịch");
//		genreRepository.save(g5);
//
//		GenreEntity g6 = new GenreEntity();
//		g6.setCode("Comedy");
//		g6.setName("Hài hước");
//		genreRepository.save(g6);
//
//		GenreEntity g7 = new GenreEntity();
//		g7.setCode("Romance");
//		g7.setName("Lãng mạn");
//		genreRepository.save(g7);
//
//		Path p1 = Paths.get("images/yourname.jpg");
//		MovieEntity m1 = new MovieEntity();
//		m1.setName("Your name ?");
//		m1.setDuration("1:30");
//		m1.setEpisodes(1L);
//		m1.setImageUrl(p1.getFileName().toString());
//		m1.setGenre(g1);
//		movieRepository.save(m1);
//		
//		Path p2 = Paths.get("images/anime.jpg");
//		MovieEntity m2 = new MovieEntity();
//		m2.setName("I Want to Eat Your Pancreas");
//		m2.setDuration("1:40");
//		m2.setEpisodes(1L);
//		m2.setImageUrl(p2.getFileName().toString());
//		m2.setGenre(g1);
//		movieRepository.save(m2);
//		
//		Path p3 = Paths.get("images/flower.jpg");
//		MovieEntity m3 = new MovieEntity();
//		m3.setName("The Fragrant Flower Blooms with Dignity");
//		m3.setDuration("2:10");
//		m3.setEpisodes(1L);
//		m3.setImageUrl(p3.getFileName().toString());
//		m3.setGenre(g7);
//		movieRepository.save(m3);
//		
//		Path p4 = Paths.get("images/horimiya.jpg");
//		MovieEntity m4 = new MovieEntity();
//		m4.setName("Horimiya");
//		m4.setDuration("1:50");
//		m4.setEpisodes(1L);
//		m4.setImageUrl(p4.getFileName().toString());
//		m4.setGenre(g4);
//		movieRepository.save(m4);
//		
//		Path p5 = Paths.get("images/noragami.jpg");
//		MovieEntity m5 = new MovieEntity();
//		m5.setName("Noragami");
//		m5.setDuration("1:10");
//		m5.setEpisodes(1L);
//		m5.setImageUrl(p5.getFileName().toString());
//		m5.setGenre(g5);
//		movieRepository.save(m5);
//		
//		Path p6 = Paths.get("images/onepiece.jpg");
//		MovieEntity m6 = new MovieEntity();
//		m6.setName("One Piece");
//		m6.setDuration("1:50");
//		m6.setEpisodes(1L);
//		m6.setImageUrl(p6.getFileName().toString());
//		m6.setGenre(g3);
//		movieRepository.save(m6);
//		
//		Path p7 = Paths.get("images/suzume.jpg");
//		MovieEntity m7 = new MovieEntity();
//		m7.setName("Suzume");
//		m7.setDuration("1:50");
//		m7.setEpisodes(1L);
//		m7.setImageUrl(p7.getFileName().toString());
//		m7.setGenre(g5);
//		movieRepository.save(m7);

//		for (int i = 0; i < 3; i++) {
//			UserEntity userEntity = new UserEntity();
//			userEntity.setFirstname(faker.name().firstName());
//			userEntity.setLastname(faker.name().lastName());
//			userEntity.setEmail(faker.internet().emailAddress());
//			userRepository.save(userEntity);
//		}
//
//		RoleEntity r1 = new RoleEntity();
//		RoleEntity r2 = new RoleEntity();
//		RoleEntity r3 = new RoleEntity();
//
//		r1.setCode("ADMIN");
//		r1.setName("quản trị viên");
//
//		r2.setCode("MANAGER");
//		r2.setName("quản lý");
//
//		r3.setCode("USER");
//		r3.setName("người dùng");
//	}
//
//}
