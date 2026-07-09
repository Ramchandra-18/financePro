package com.financepro.financepro.service;

import com.financepro.financepro.dto.DashboardResponse;
import com.financepro.financepro.dto.DashboardSummaryDTO;
import com.financepro.financepro.dto.RoleDashboardDTO;

public interface DashboardService {

    DashboardResponse getDashboard();
    DashboardSummaryDTO getSummary();
    RoleDashboardDTO getRoleDashboard(
            String role);
}