package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.Foreclosure;

public interface ForeclosureService {

    Foreclosure calculateForeclosure(Long loanId);

    List<Foreclosure> getAllForeclosures();

    Foreclosure getForeclosureByLoan(Long loanId);
}