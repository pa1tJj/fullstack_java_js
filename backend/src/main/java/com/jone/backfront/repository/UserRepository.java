package com.jone.backfront.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jone.backfront.entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>{

	public Optional<UserEntity> findByUsername(String username);
}
