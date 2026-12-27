package com.springlearningproject.springai.repository;

import com.springlearningproject.springai.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
}