
package com.cts;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.cts.controller.UserController;
import com.cts.entity.User;
import com.cts.service.UserService;

@WebMvcTest(UserController.class)
class UserControllerTests {

    @Autowired
    private MockMvc mockMvc;

    // Mock the service layer
    @MockBean
    private UserService userService;

    // 1. Test GET all users
    @Test
    void shouldReturnAllUsers() throws Exception {

        List<User> users = Arrays.asList(
            new User(1L, "Shek", "shekjava@gmail.com"),
            new User(2L, "Vijay", "vijay@gmail.com")
        );

        when(userService.getAllUsers()).thenReturn(users);

        mockMvc.perform(get("/users/all"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.length()").value(2))
               .andExpect(jsonPath("$[0].username").value("Shek"))
               .andExpect(jsonPath("$[1].username").value("Vijay"));

        verify(userService, times(1)).getAllUsers();
    }

    // 2. Test GET user by ID
    @Test
    void shouldReturnUserById() throws Exception {

        User user = new User(1L, "Shek", "shekjava@gmail.com");

        when(userService.getUserById(1L)).thenReturn(user);

        mockMvc.perform(get("/users/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").value(1))
               .andExpect(jsonPath("$.username").value("Shek"))
               .andExpect(jsonPath("$.email")
                          .value("shekjava@gmail.com"));

        verify(userService).getUserById(1L);
    }

    // 3. Test POST - Create user
    @Test
    void shouldCreateNewUser() throws Exception {

        User savedUser = new User(
            3L, "Arjun", "arjun@gmail.com");

        when(userService.saveUser(any(User.class)))
                .thenReturn(savedUser);

        String json = """
            {
                "username": "Arjun",
                "email": "arjun@gmail.com"
            }
            """;

        mockMvc.perform(post("/users/save")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
               .andExpect(status().isCreated())
               .andExpect(jsonPath("$.id").value(3))
               .andExpect(jsonPath("$.username").value("Arjun"))
               .andExpect(jsonPath("$.email")
                          .value("arjun@gmail.com"));

        verify(userService).saveUser(any(User.class));
    }

    // 4. Test PUT - Update user
    @Test
    void shouldUpdateUser() throws Exception {

        User updatedUser = new User(
            1L, "Shek Kumar", "shek@gmail.com");

        when(userService.updateUser(
                eq(1L), any(User.class)))
                .thenReturn(updatedUser);

        String json = """
            {
                "username": "Shek Kumar",
                "email": "shek@gmail.com"
            }
            """;

        mockMvc.perform(put("/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.username")
                          .value("Shek Kumar"))
               .andExpect(jsonPath("$.email")
                          .value("shek@gmail.com"));

        verify(userService).updateUser(
                eq(1L), any(User.class));
    }

    // 5. Test DELETE user
    @Test
    void shouldDeleteUser() throws Exception {

        doNothing().when(userService).deleteUserById(1L);

        mockMvc.perform(delete("/users/1"))
               .andExpect(status().isOk())
               .andExpect(content().string(
                   "User deleted successfully with ID: 1"));

        verify(userService).deleteUserById(1L);
    }
}
