package com.example.multi_datasource.user.service;

import com.example.multi_datasource.user.entity.User;
import com.example.multi_datasource.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserServiceIntegrationTest {

    @Autowired
    UserService userService;

    @Autowired
    UserRepository userRepository;

    @BeforeEach
    public void setUp() {
        userRepository.deleteAll();
    }

    @Test
    public void aValidUserShouldBeCreated() {
        User user = User.builder().userId(12).name("example").build();
        User createdUser = userService.addUser(user);
        assertEquals(user.getUserId(), createdUser.getUserId());
        assertEquals(user.getName(), createdUser.getName());
    }

    @Test
    public void allUsersShouldBeRetrieved() {
        User user = User.builder().userId(12).name("example").build();
        User secondUser = User.builder().userId(13).name("example 2").build();
        userService.addUser(user);
        userService.addUser(secondUser);

        List<User> users = userService.getUsers();
        assertEquals(2, users.size());
    }


}