package com.financepro.financepro.dto;

import java.time.LocalDate;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DocumentResponse {

    private Long documentId;

    private String fileName;

    private String fileType;

    private String documentUrl;

    private LocalDate uploadedDate;

    private Long customerId;

    private String customerName;
}