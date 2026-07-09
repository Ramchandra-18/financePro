package com.financepro.financepro.service;

import com.financepro.financepro.dto.FraudCheckResponse;
import com.financepro.financepro.dto.FraudDashboardResponse;

public interface FraudDetectionService {

    FraudCheckResponse checkFraud(Long customerId);

    FraudDashboardResponse dashboard();

}