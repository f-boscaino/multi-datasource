package com.example.multi_datasource.user.controller;

import com.example.multi_datasource.user.entity.User;
import com.example.multi_datasource.user.repository.UserRepository;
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
class UserControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        userRepository.deleteAll();
    }


    @Test
    void aGetRequestWithEmptyTableShouldReturnAnEmptyResponse() {
        restTestClient.get()
                .uri("http://localhost:%d/user".formatted(port))
                .exchange()
                .expectBody(String.class)
                .isEqualTo("[]");
    }

    @Test
    void aGetRequestWithUsersShouldReturnSomeResults() {
        userRepository.save(User.builder().userId(1).name("test").build());

        restTestClient.get()
                .uri("http://localhost:%d/user".formatted(port))
                .exchange()
                .expectBody(String.class)
                .isEqualTo("[{\"userId\":1,\"name\":\"test\"}]");
    }

    @Test
    void aPostRequestShouldCreateANewUser() {
        restTestClient.post()
                .uri("http://localhost:%d/user".formatted(port))
                .body("{\"userId\":1,\"name\":\"test\"}")
                .header("content-type", "application/json")
                .exchange()
                .expectBody(String.class)
                .isEqualTo("{\"userId\":1,\"name\":\"test\"}");
        Optional<User> result = userRepository.findById(1);
        assertTrue(result.isPresent());
        assertEquals(1, result.get().getUserId());
    }
}