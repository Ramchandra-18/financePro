package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.financepro.financepro.dto.DocumentResponse;
import com.financepro.financepro.service.DocumentService;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @PostMapping(
            value="/upload/{customerId}",
            consumes=MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public DocumentResponse uploadDocument(
            @PathVariable Long customerId,
            @RequestParam("file") MultipartFile file) {

        return documentService.uploadDocument(
                customerId,
                file);
    }

    @GetMapping("/customer/{customerId}")
    public List<DocumentResponse> getDocuments(
            @PathVariable Long customerId) {

        return documentService.getCustomerDocuments(
                customerId);
    }

    @DeleteMapping("/{documentId}")
    public String deleteDocument(
            @PathVariable Long documentId) {

        documentService.deleteDocument(documentId);

        return "Document Deleted Successfully";
    }
}