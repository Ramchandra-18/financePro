package com.financepro.financepro.mapper;

import org.springframework.stereotype.Component;

import com.financepro.financepro.dto.DocumentResponse;
import com.financepro.financepro.entity.Document;

@Component
public class DocumentMapper {

    public DocumentResponse toResponse(
            Document document) {

        return DocumentResponse.builder()

                .documentId(
                        document.getDocumentId())

                .fileName(
                        document.getFileName())

                .fileType(
                        document.getFileType())

                .documentUrl(
                        document.getFilePath())

                .uploadedDate(
                        document.getUploadedDate())

                .customerId(
                        document.getCustomer().getCustomerId())

                .customerName(
                        document.getCustomer()
                                .getUser()
                                .getFullName())

                .build();
    }
}