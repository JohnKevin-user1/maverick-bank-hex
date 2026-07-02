package com.hexaware.maverickbank.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.maverickbank.dto.UserDTO;

@SpringBootTest
class UserServiceTest {

    @Autowired
    private IUserService userService;

    @Test
    void testRegisterUser() {

        UserDTO user = new UserDTO();

        user.setUsername("testuser100");
        user.setEmail("testuser100@gmail.com");
        user.setPassword("test123");
        user.setRole("CUSTOMER");

        UserDTO savedUser = userService.registerUser(user);

        assertNotNull(savedUser);
        assertNotNull(savedUser.getUserId());
        assertEquals("testuser100", savedUser.getUsername());
        assertEquals("testuser100@gmail.com", savedUser.getEmail());
        assertEquals("CUSTOMER", savedUser.getRole());

    }

    @Test
    void testGetUserById() {

        UserDTO user = userService.getUserById(1);

        assertNotNull(user);
        assertEquals(1, user.getUserId());

    }

    @Test
    void testGetAllUsers() {

        List<UserDTO> users = userService.getAllUsers();

        assertNotNull(users);

    }

    @Test
    void testUpdateUser() {

        UserDTO user = new UserDTO();

        user.setUsername("updateduser");
        user.setEmail("updated@gmail.com");
        user.setPassword("updated123");
        user.setRole("ADMIN");

        UserDTO updatedUser = userService.updateUser(1, user);

        assertEquals("updateduser", updatedUser.getUsername());
        assertEquals("updated@gmail.com", updatedUser.getEmail());
        assertEquals("ADMIN", updatedUser.getRole());

    }

    @Test
    void testDeleteUser() {

        UserDTO user = new UserDTO();

        user.setUsername("deleteuser");
        user.setEmail("deleteuser@gmail.com");
        user.setPassword("delete123");
        user.setRole("CUSTOMER");

        UserDTO savedUser = userService.registerUser(user);

        String result = userService.deleteUser(savedUser.getUserId());

        assertEquals("User Deleted Successfully", result);

    }

}