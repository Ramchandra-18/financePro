package com.financepro.financepro.controller;

import com.financepro.financepro.dto.UserDTO;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.service.UserService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public User createUser(
            @Valid @RequestBody UserDTO userDTO) {

        return userService.createUser(userDTO);
    }
}