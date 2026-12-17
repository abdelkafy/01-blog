package com.blog.core.service.Post;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ImageService {
    private static final long MAX_IMAGE_SIZE_BYTES = 5 * 1024 * 1024;
    private static final Map<String, String> ALLOWED_IMAGE_TYPES = Map.of(
            "image/jpeg", ".jpg",
            "image/png", ".png",
            "image/gif", ".gif",
            "image/webp", ".webp");

    private String uploadDir;

    public ImageService(@Value("${upload.dir:uploads}") String uploadDir){
        this.uploadDir=uploadDir;
    }
    public String saveImage(MultipartFile image,String label){
        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException(label + " image is required");
        }
        if (image.getSize() > MAX_IMAGE_SIZE_BYTES) {
            throw new IllegalArgumentException(label + " image must not exceed 5MB");
        }
        String extension = ALLOWED_IMAGE_TYPES.get(image.getContentType());
        if (extension == null) {
            throw new IllegalArgumentException(
                    "Unsupported image type, allowed types: " + ALLOWED_IMAGE_TYPES.keySet());
        }
        String imageName = UUID.randomUUID().toString() + extension;
        Path uploadPath = Path.of(uploadDir).toAbsolutePath().normalize();
        try (InputStream inputStream = image.getInputStream()) {
            Files.createDirectories(uploadPath);
            Files.copy(inputStream, uploadPath.resolve(imageName), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not save " + label.toLowerCase() + " image", exception);
        }
        return imageName;
    }
}
