package com.spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.entity.TaskEntity;
import com.spring.entity.UserEntity;

@Repository
public interface TaskDao extends JpaRepository<TaskEntity, String> {
List<TaskEntity> findByUserEntity(UserEntity userEntity);
}
