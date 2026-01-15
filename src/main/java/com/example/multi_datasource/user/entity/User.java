package com.example.multi_datasource.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PersistenceUnit;
import lombok.Data;

@Data
@PersistenceUnit(unitName = "user_db")
@Entity(name = "users")
public class User {
    @Id
    int userId;
    String name;
}
