package com.example.loggingdemo.repository;

import com.example.loggingdemo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // Inherits standard database operations automatically
}