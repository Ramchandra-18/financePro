package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.dto.AuditLogDTO;
import com.financepro.financepro.entity.AuditLog;

public interface AuditLogService {

    AuditLog createLog(AuditLogDTO dto);

    List<AuditLog> getAllLogs();

    List<AuditLog> getLogsByUser(String user);

    List<AuditLog> getLogsByAction(String action);
}