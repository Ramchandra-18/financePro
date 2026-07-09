package com.financepro.financepro.entity;

import com.financepro.financepro.enums.DocumentType;
import com.financepro.financepro.enums.VerificationStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loan_documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;

    private String fileName;

    private String filePath;

    @Enumerated(EnumType.STRING)
    private DocumentType documentType;

    @Enumerated(EnumType.STRING)
    private VerificationStatus verificationStatus;

    @ManyToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;
}