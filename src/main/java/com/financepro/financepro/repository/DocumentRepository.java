package com.financepro.financepro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.Document;

public interface DocumentRepository
        extends JpaRepository<Document, Long> {

    List<Document> findByCustomerCustomerId(
            Long customerId);
}