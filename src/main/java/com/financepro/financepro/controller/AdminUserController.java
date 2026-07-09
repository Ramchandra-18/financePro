package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.User;
import com.financepro.financepro.service.AdminUserService;

@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    @GetMapping("/pending")
    public List<User> getPendingUsers() {

        return adminUserService.getPendingUsers();
    }

    @PutMapping("/{userId}/approve")
    public User approveUser(
            @PathVariable Long userId) {

        return adminUserService.approveUser(userId);
    }

    @PutMapping("/{userId}/reject")
    public User rejectUser(
            @PathVariable Long userId) {

        return adminUserService.rejectUser(userId);
    }
}