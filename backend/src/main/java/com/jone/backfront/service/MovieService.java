package com.jone.backfront.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jone.backfront.entity.GenreEntity;
import com.jone.backfront.entity.MovieEntity;
import com.jone.backfront.model.MovieDTO;
import com.jone.backfront.model.MovieRequest;
import com.jone.backfront.model.MovieResponse;
import com.jone.backfront.repository.GenreRepository;
import com.jone.backfront.repository.MovieRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovieService {
	private final MovieRepository movieRepository;
	private final ModelMapper modelMapper;
	private final GenreRepository genreRepository;

	public List<MovieResponse> movieList(MovieRequest movieRequest, Pageable pageable) {
		Page<MovieEntity> movieEntities = movieRepository.findAll(pageable);
		if(movieRequest.getName() != null || movieRequest.getGenre() != null) {
			if(movieRequest.getName() != null && movieRequest.getGenre().equals("")) {
				movieEntities = movieRepository.findByNameContaining(movieRequest.getName(), pageable);
			}
			if(movieRequest.getGenre() != null && movieRequest.getName().equals("")) {
				GenreEntity genreEntity = genreRepository.findByCode(movieRequest.getGenre());
				movieEntities = movieRepository.findByGenre(genreEntity, pageable);
			}
			if(movieRequest.getName() != null && !movieRequest.getGenre().equals("") && !movieRequest.getName().equals("")){
				GenreEntity genreEntity = genreRepository.findByCode(movieRequest.getGenre());
				movieEntities = movieRepository.findByNameContainingAndGenreId(movieRequest.getName(), genreEntity.getId(), pageable);
			}
		}
		List<MovieResponse> result = new ArrayList<>();
		for(MovieEntity item : movieEntities) {
			MovieResponse movieResponse = modelMapper.map(item, MovieResponse.class);
			movieResponse.setGenre(item.getGenre().getName());
			result.add(movieResponse);
		}
		return result;
	}
	
	private static final Path path = Paths.get("images"); //tạo thẳng thư mục vào project
	public String convertImage(MultipartFile imageUrl) {
		try {
			if(!Files.exists(path)) {
				Files.createDirectories(path);
			}
			Path target = path.resolve(imageUrl.getOriginalFilename());
			imageUrl.transferTo(target);
		} catch (Exception e) {
			// TODO: handle exception
		}
		return imageUrl.getOriginalFilename();
	}
	
	public MovieDTO getRender() {
		MovieDTO movie = new MovieDTO();
		movie.setName(null);
		movie.setDuration(null);
		movie.setEpisodes(null);
		movie.setGenres(getGenres());
		return movie;
	}
	
	public void addOrUpdateMovie(MovieDTO movieDTO, MultipartFile imageUrl) {
		MovieEntity movieEntity = modelMapper.map(movieDTO, MovieEntity.class);
		movieEntity.setGenre(genreRepository.findByCode(movieDTO.getGenre()));
		movieEntity.setImageUrl(convertImage(imageUrl));
		movieRepository.save(movieEntity);
	}
	
	public MovieResponse getMovieById(Long id) {
		Optional<MovieEntity> movieEntity = movieRepository.findById(id);
		MovieResponse movieResponse = modelMapper.map(movieEntity, MovieResponse.class);
		movieResponse.setGenres(getGenres());
		movieResponse.setGenre(movieEntity.get().getGenre().getCode());
		return movieResponse;
	}
	
	public Map<Object, Object> getGenres() {
		Map<Object, Object> genres = new HashMap<Object, Object>();
		for(GenreEntity item : genreRepository.findAll()) {
			genres.put(item.getCode(), item.getName());
		}
		return genres;
	}
	
	public void getDeleteMovie(Long id) {
		if(id != null) {
			movieRepository.delete(movieRepository.findById(id).get());
		}
		return;
	}
	
	public int getTotalPage() {
		Long total = movieRepository.count();
		return (int) Math.ceil((double)total/4);
	}
}
