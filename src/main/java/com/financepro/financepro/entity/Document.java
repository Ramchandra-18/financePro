package com.financepro.financepro.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "documents")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;

    private String fileName;

    private String fileType;

    // Cloudinary Secure URL
    @Column(length = 1000)
    private String filePath;

    // Cloudinary Public ID
    private String publicId;

    private LocalDate uploadedDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}