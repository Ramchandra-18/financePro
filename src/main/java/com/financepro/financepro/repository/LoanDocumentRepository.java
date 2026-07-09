package com.financepro.financepro.repository;

import com.financepro.financepro.entity.LoanDocument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanDocumentRepository
        extends JpaRepository<LoanDocument, Long> {
}