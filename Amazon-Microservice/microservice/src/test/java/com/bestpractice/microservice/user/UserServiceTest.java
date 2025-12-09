package com.bestpractice.microservice.user;



import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;



class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user1;
    private User user2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user1 = new User("John", "john@example.com", "pass123");
        user1.setId(1L);
        user2 = new User("Jane", "jane@example.com", "pass456");
        user2.setId(2L);
    }

    @Test
    void testCreateUser() {
        when(userRepository.save(user1)).thenReturn(user1);
        User saved = userService.createUser(user1);
        assertEquals("John", saved.getName());
    }

    @Test
    void testGetAllUsers() {
        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2));
        List<User> users = userService.getAllUsers();
        assertEquals(2, users.size());
    }

    @Test
    void testGetUser() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user1));
        Optional<User> user = userService.getUser(1L);
        assertTrue(user.isPresent());
        assertEquals("John", user.get().getName());
    }

    @Test
    void testUpdateUser() {
        User newData = new User("Johnny", "johnny@example.com", "newpass");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user1));
        when(userRepository.save(any(User.class))).thenReturn(newData);

        User updated = userService.updateUser(1L, newData);
        assertEquals("Johnny", updated.getName());
        assertEquals("johnny@example.com", updated.getEmail());
    }

    @Test
    void testDeleteUser() {
        doNothing().when(userRepository).deleteById(1L);
        userService.deleteUser(1L);
        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteAllUsers() {
        doNothing().when(userRepository).deleteAll();
        userService.deleteAllUsers();
        verify(userRepository, times(1)).deleteAll();
    }
}
