package com.financepro.financepro.controller;

import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.LoanStatementDTO;
import com.financepro.financepro.service.LoanStatementService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/loan-statements")
public class LoanStatementController {

    private final LoanStatementService service;

    public LoanStatementController(
            LoanStatementService service) {

        this.service = service;
    }

    @GetMapping("/{loanId}")
    public LoanStatementDTO getStatement(
            @PathVariable Long loanId) {

        return service.getStatement(loanId);
    }
    @GetMapping("/pdf/{loanId}")
    public ResponseEntity<byte[]> downloadPdf(
            @PathVariable Long loanId) {

        byte[] pdf =
                service.generatePdf(loanId);

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=LoanStatement.pdf")

                .contentType(
                        MediaType.APPLICATION_PDF)

                .body(pdf);
    }
}