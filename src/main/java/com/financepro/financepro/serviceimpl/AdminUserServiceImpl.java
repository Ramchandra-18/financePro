package com.financepro.financepro.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.financepro.financepro.entity.User;
import com.financepro.financepro.enums.UserStatus;
import com.financepro.financepro.exception.ResourceNotFoundException;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.service.AdminUserService;
import com.financepro.financepro.service.EmailService;

@Service
@Transactional
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    @Override
    public List<User> getPendingUsers() {

        return userRepository.findByStatus(UserStatus.PENDING);
    }

    @Override
    public User approveUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Not Found"));

        System.out.println("Before: " + user.getStatus());

        user.setStatus(UserStatus.ACTIVE);

        System.out.println("After: " + user.getStatus());

        User saved = userRepository.save(user);

        System.out.println("Saved: " + saved.getStatus());

        emailService.sendEmail(
                saved.getEmail(),
                "FinancePro Account Approved",
                "Dear " + saved.getFullName()
                        + ",\n\nYour account has been approved successfully."
                        + "\nYou can now login to FinancePro.");

        return saved;
    }

    @Override
    public User rejectUser(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Not Found"));

        user.setStatus(UserStatus.REJECTED);

        User saved = userRepository.save(user);

        emailService.sendEmail(
                saved.getEmail(),
                "FinancePro Registration Rejected",
                "Dear " + saved.getFullName()
                        + ",\n\nUnfortunately your registration has been rejected."
                        + "\nPlease contact the administrator for more information.");

        return saved;
    }
}