package com.example.multi_datasource.activity.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.PersistenceUnit;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@PersistenceUnit(unitName = "activity_db")
@Entity
public class Activity {
    @Id
    int activityId;
    String name;
}
