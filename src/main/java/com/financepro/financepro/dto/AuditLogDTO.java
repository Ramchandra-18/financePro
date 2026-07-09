package com.financepro.financepro.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditLogDTO {

    private String action;

    private String performedBy;

    private String description;
}