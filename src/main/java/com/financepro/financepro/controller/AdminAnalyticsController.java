package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


import com.financepro.financepro.dto.DashboardAnalyticsResponse;


import com.financepro.financepro.service.AdminAnalyticsService;

@RestController
@RequestMapping("/admin/analytics")
public class AdminAnalyticsController {

    @Autowired
    private AdminAnalyticsService analyticsService;

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public DashboardAnalyticsResponse dashboard() {
        return analyticsService.getDashboard();
    }

  

 

   
}