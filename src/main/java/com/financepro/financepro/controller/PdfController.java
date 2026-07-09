package com.financepro.financepro.controller;

import java.io.ByteArrayInputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.service.PdfService;

@RestController
@RequestMapping("/pdf")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @GetMapping("/loan/{loanId}")
    public ResponseEntity<InputStreamResource>
    generatePdf(
            @PathVariable Long loanId) {

        ByteArrayInputStream pdf =
                pdfService
                        .generateLoanStatementPdf(
                                loanId);

        HttpHeaders headers =
                new HttpHeaders();

        headers.add(
                "Content-Disposition",
                "inline; filename=loan_statement.pdf");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(
                        new InputStreamResource(
                                pdf));
    }
}