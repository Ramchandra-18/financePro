package com.financepro.financepro.serviceimpl;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.financepro.financepro.service.CloudinaryService;

@Service
public class CloudinaryServiceImpl
        implements CloudinaryService {

    @Autowired
    private Cloudinary cloudinary;

    @Override
    public Map uploadFile(
            MultipartFile file)
            throws IOException {

        return cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.emptyMap());
    }

    @Override
    public void deleteFile(
            String publicId)
            throws IOException {

        cloudinary.uploader().destroy(
                publicId,
                ObjectUtils.emptyMap());
    }
}