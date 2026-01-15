package com.example.multi_datasource.user.repository;

import com.example.multi_datasource.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
