package com.example.multi_datasource.activity.service;

import com.example.multi_datasource.activity.entity.Activity;
import com.example.multi_datasource.activity.repository.ActivityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ActivityServiceIntegrationTest {
    @Autowired
    ActivityService activityService;

    @Autowired
    ActivityRepository activityRepository;

    @BeforeEach
    public void setUp() {
        activityRepository.deleteAll();
    }

    @Test
    public void aValidActivityShouldBeCreated() {
        Activity activity = Activity.builder().activityId(12).name("example").build();
        Activity createdActivity = activityService.addActivity(activity);
        assertEquals(activity.getActivityId(), createdActivity.getActivityId());
        assertEquals(activity.getName(), createdActivity.getName());
    }

    @Test
    public void allActivitiesShouldBeRetrieved() {
        Activity activity = Activity.builder().activityId(12).name("example").build();
        Activity secondActivity = Activity.builder().activityId(13).name("example 2").build();
        activityService.addActivity(activity);
        activityService.addActivity(secondActivity);

        List<Activity> activities = activityService.getActivities();
        assertEquals(2, activities.size());
    }
}