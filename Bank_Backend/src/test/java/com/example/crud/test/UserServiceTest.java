package com.example.crud.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.crud.Entity.User;
import com.example.crud.repo.UserRepository;
import com.example.crud.service.UserService;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setUsername("john");
        user.setPassword("plainPassword");
    }

    // ✅ Test findByUsername
    @Test
    void testFindByUsername() {
        when(userRepository.findByUsername("john")).thenReturn(user);

        User found = userService.findByUsername("john");

        assertNotNull(found);
        assertEquals("john", found.getUsername());
    }

    // ✅ Test addData
    @Test
    void testAddData() {
        when(passwordEncoder.encode("plainPassword")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        User saved = userService.addData(user);

        assertEquals("encodedPassword", saved.getPassword());
        assertNotNull(saved.getCreatedAt());
    }

}
