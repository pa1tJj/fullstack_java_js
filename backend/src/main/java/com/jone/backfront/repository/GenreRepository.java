package com.jone.backfront.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jone.backfront.entity.GenreEntity;

public interface GenreRepository extends JpaRepository<GenreEntity, Long>{
	public GenreEntity findByCode(String code);
}
