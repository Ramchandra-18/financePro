package com.financepro.financepro.serviceimpl;

import java.io.File;
import java.util.stream.Collectors;

import com.financepro.financepro.dto.DocumentResponse;
import com.financepro.financepro.mapper.DocumentMapper;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.financepro.financepro.entity.Customer;
import com.financepro.financepro.entity.Document;
import com.financepro.financepro.repository.CustomerRepository;
import com.financepro.financepro.repository.DocumentRepository;
import com.financepro.financepro.service.CloudinaryService;
import com.financepro.financepro.service.DocumentService;

@Service
public class DocumentServiceImpl
        implements DocumentService {

    private final String uploadDir =
            System.getProperty("user.home")
                    + File.separator
                    + "FinanceProUploads";

    @Autowired
    private DocumentRepository documentRepository;
    @Autowired
    private DocumentMapper documentMapper;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CloudinaryService cloudinaryService;
    @Override
    public DocumentResponse uploadDocument(
            Long customerId,
            MultipartFile file) {

        Customer customer =
                customerRepository.findById(customerId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Customer Not Found"));

        try {

            Map result =
                    cloudinaryService.uploadFile(file);

            Document document =
                    Document.builder()
                            .fileName(file.getOriginalFilename())
                            .fileType(file.getContentType())
                            .filePath(result.get("secure_url").toString())
                            .publicId(result.get("public_id").toString())
                            .uploadedDate(LocalDate.now())
                            .customer(customer)
                            .build();

            Document saved =
                    documentRepository.save(document);

            return documentMapper.toResponse(saved);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Cloudinary Upload Failed : "
                            + e.getMessage());
        }
    }
    

    @Override
    public List<DocumentResponse> getCustomerDocuments(
            Long customerId) {

        return documentRepository
                .findByCustomerCustomerId(customerId)
                .stream()
                .map(documentMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    public void deleteDocument(
            Long documentId) {

        Document document =
                documentRepository.findById(documentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Document Not Found"));

        try {

            cloudinaryService.deleteFile(
                    document.getPublicId());

        } catch (Exception e) {

            throw new RuntimeException(
                    "Cloudinary Delete Failed : "
                            + e.getMessage());
        }

        documentRepository.delete(document);
    }
}