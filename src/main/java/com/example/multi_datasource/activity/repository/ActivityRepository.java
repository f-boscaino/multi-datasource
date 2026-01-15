package com.example.multi_datasource.activity.repository;

import com.example.multi_datasource.activity.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity, Integer> {
}
