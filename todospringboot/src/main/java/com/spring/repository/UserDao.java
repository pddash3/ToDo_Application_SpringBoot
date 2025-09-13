package com.spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.entity.UserEntity;

@Repository
public interface UserDao  extends JpaRepository<UserEntity, String>{
UserEntity findByName(String name);
}
