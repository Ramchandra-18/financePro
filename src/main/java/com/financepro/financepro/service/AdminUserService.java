package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.User;

public interface AdminUserService {

    List<User> getPendingUsers();

    User approveUser(Long userId);

    User rejectUser(Long userId);
}