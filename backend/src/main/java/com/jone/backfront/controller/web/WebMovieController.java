package com.jone.backfront.controller.web;

import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jone.backfront.model.MovieRender;
import com.jone.backfront.model.MovieRequest;
import com.jone.backfront.model.MovieResponse;
import com.jone.backfront.service.MovieService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/web/")
@RequiredArgsConstructor
public class WebMovieController {
	private final MovieRender movieRender;
	private final MovieService movieService;

	@PostMapping("/movies")
	public MovieRender getMovies(@RequestBody MovieRequest movieRequest) {
		movieRender.setMovieResponses(movieService.movieList(movieRequest, PageRequest.of(movieRequest.getPageNumber() - 1, movieRequest.getPageSize())));
		movieRender.setTotalPage(movieService.getTotalPage());
		movieRender.setGenres(movieService.getGenres());
		return movieRender;
	}
	
	@GetMapping("/movie-detail")
	public MovieResponse movieDetail(@RequestParam Long movieId) {
		return movieService.getMovieById(movieId);
	}
}
