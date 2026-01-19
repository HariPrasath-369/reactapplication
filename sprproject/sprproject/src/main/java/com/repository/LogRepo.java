package com.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.LoginEntity;

public interface  LogRepo extends JpaRepository<LoginEntity, Integer>  {
     Optional<LoginEntity> findByUsername(String username);
    Optional<LoginEntity> findByEmail(String email);
}
