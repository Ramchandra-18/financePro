package com.financepro.financepro.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.AuditLogDTO;
import com.financepro.financepro.entity.AuditLog;
import com.financepro.financepro.repository.AuditLogRepository;
import com.financepro.financepro.service.AuditLogService;

@Service
public class AuditLogServiceImpl
        implements AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public AuditLog createLog(AuditLogDTO dto) {

        AuditLog log =
                AuditLog.builder()
                .action(dto.getAction())
                .performedBy(dto.getPerformedBy())
                .description(dto.getDescription())
                .actionTime(LocalDateTime.now())
                .build();

        return auditLogRepository.save(log);
    }

    @Override
    public List<AuditLog> getAllLogs() {
        return auditLogRepository.findAll();
    }

    @Override
    public List<AuditLog> getLogsByUser(
            String user) {

        return auditLogRepository
                .findByPerformedBy(user);
    }

    @Override
    public List<AuditLog> getLogsByAction(
            String action) {

        return auditLogRepository
                .findByAction(action);
    }
}