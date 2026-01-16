package com.example.multi_datasource.activity.controller;

import com.example.multi_datasource.activity.entity.Activity;
import com.example.multi_datasource.activity.repository.ActivityRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
class ActivityControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    ActivityRepository activityRepository;

    @BeforeEach
    public void setUp() {
        activityRepository.deleteAll();
    }


    @Test
    void aGetRequestWithEmptyTableShouldReturnAnEmptyResponse() {
        restTestClient.get()
                .uri("http://localhost:%d/activity".formatted(port))
                .exchange()
                .expectBody(String.class)
                .isEqualTo("[]");
    }

    @Test
    void aGetRequestWithActivitiesShouldReturnSomeResults() {
        activityRepository.save(Activity.builder().activityId(1).name("test").build());

        restTestClient.get()
                .uri("http://localhost:%d/activity".formatted(port))
                .exchange()
                .expectBody(String.class)
                .isEqualTo("[{\"activityId\":1,\"name\":\"test\"}]");
    }

    @Test
    void aPostRequestShouldCreateANewActivity() {
        restTestClient.post()
                .uri("http://localhost:%d/activity".formatted(port))
                .body("{\"activityId\":1,\"name\":\"test\"}")
                .header("content-type", "application/json")
                .exchange()
                .expectBody(String.class)
                .isEqualTo("{\"activityId\":1,\"name\":\"test\"}");
        Optional<Activity> result = activityRepository.findById(1);
        assertTrue(result.isPresent());
        assertEquals(1, result.get().getActivityId());
    }
}