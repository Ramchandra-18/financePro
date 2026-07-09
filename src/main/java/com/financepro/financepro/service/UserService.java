package com.financepro.financepro.service;

import com.financepro.financepro.dto.UserDTO;
import com.financepro.financepro.entity.User;

public interface UserService {

    User createUser(UserDTO userDTO);
}