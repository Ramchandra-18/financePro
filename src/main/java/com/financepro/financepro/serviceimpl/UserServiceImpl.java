package com.financepro.financepro.serviceimpl;

import com.financepro.financepro.dto.UserDTO;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.enums.UserRole;
import com.financepro.financepro.enums.UserStatus;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User createUser(UserDTO dto) {

        User user = new User();

        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setStatus(UserStatus.PENDING);
        user.setRole(UserRole.CUSTOMER);
        

        return userRepository.save(user);
    }
}