package com.financepro.financepro.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.financepro.financepro.dto.DocumentResponse;

public interface DocumentService {

    DocumentResponse uploadDocument(
            Long customerId,
            MultipartFile file);

    List<DocumentResponse> getCustomerDocuments(
            Long customerId);

    void deleteDocument(
            Long documentId);
}