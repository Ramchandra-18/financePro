package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.AuditLogDTO;
import com.financepro.financepro.entity.AuditLog;
import com.financepro.financepro.service.AuditLogService;

@RestController
@RequestMapping("/audit-logs")
public class AuditLogController {

    @Autowired
    private AuditLogService auditLogService;
   

    @PostMapping
    public AuditLog createLog(
            @RequestBody AuditLogDTO dto) {

        return auditLogService.createLog(dto);
    }

    @GetMapping
    public List<AuditLog> getAllLogs() {

        return auditLogService.getAllLogs();
    }

    @GetMapping("/user/{user}")
    public List<AuditLog> getLogsByUser(
            @PathVariable String user) {

        return auditLogService
                .getLogsByUser(user);
    }

    @GetMapping("/action/{action}")
    public List<AuditLog> getLogsByAction(
            @PathVariable String action) {

        return auditLogService
                .getLogsByAction(action);
    }
}