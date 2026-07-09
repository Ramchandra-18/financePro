package com.financepro.financepro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.AuditLog;

public interface AuditLogRepository
        extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findByPerformedBy(String performedBy);

    List<AuditLog> findByAction(String action);
}