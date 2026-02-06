package com.jone.backfront.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jone.backfront.entity.GenreEntity;
import com.jone.backfront.entity.MovieEntity;

public interface MovieRepository extends JpaRepository<MovieEntity, Long>{
	Page<MovieEntity> findByNameContaining(String name, Pageable pageable);
	Page<MovieEntity> findByGenre(GenreEntity genreEntity, Pageable pageable);
	Page<MovieEntity> findByNameContainingAndGenreId(String name, Long genreId, Pageable pageable);
}
