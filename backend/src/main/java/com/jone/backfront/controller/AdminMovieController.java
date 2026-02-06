package com.jone.backfront.controller;

import java.util.Map;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jone.backfront.model.MovieDTO;
import com.jone.backfront.model.MovieRender;
import com.jone.backfront.model.MovieRequest;
import com.jone.backfront.model.MovieResponse;
import com.jone.backfront.service.MovieService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
public class AdminMovieController {
	private final MovieService movieService;
	private final MovieRender movieRender;

	@PostMapping("/movies")
	public MovieRender movieList(@RequestBody MovieRequest movieRequest) {
		movieRender.setTotalPage(movieService.getTotalPage());
		movieRender.setMovieResponses(movieService.movieList(movieRequest, PageRequest.of(movieRequest.getPageNumber() - 1, movieRequest.getPageSize())));
		movieRender.setGenres(movieService.getGenres());
		return movieRender;
	}
	
	@PostMapping(value = "/movie-edit", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> getMovieEdit(@RequestPart("movie") MovieDTO movieDTO, @RequestPart("image") MultipartFile image) {
		movieService.addOrUpdateMovie(movieDTO, image);
		return ResponseEntity.ok(Map.of("message", "successfully!"));
	}
	
	@GetMapping("/form-edit")
	public MovieDTO getRenderMovieEdit() {
		return movieService.getRender();
	}
	
	@GetMapping("/movie-edit/{movieId}")
	public MovieResponse getMovieById(@PathVariable Long movieId) {
		return movieService.getMovieById(movieId);
	}
	
	@DeleteMapping("/delete-movie/{movieId}")
	public ResponseEntity<?> getDeleteMovie(@PathVariable Long movieId) {
		movieService.getDeleteMovie(movieId);
		return ResponseEntity.ok((Map.of("message", "delete successfully!")));
	}
	
	@PostMapping("/for-admin-manager")
	public ResponseEntity<String> getLog() {
		return ResponseEntity.ok("truy cập thành công phòng dành cho admin và manager");
	}
	
	@PostMapping("/for-staff")
	public ResponseEntity<String> getLogStaf() {
		return ResponseEntity.ok("truy cập thành công phòng cho staff");
	}
	
	@PostMapping("/for-admin")
	public ResponseEntity<String> getLogAdmin() {
		return ResponseEntity.ok("truy cập thành công phòng cho ADMIN");
	}
	
	@PostMapping("/for-manager")
	public ResponseEntity<String> getLogManager() {
		return ResponseEntity.ok("truy cập thành công phòng cho manager");
	}
}
