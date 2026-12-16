package com.blog.core.service.Post;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.blog.core.mappers.Posts.PostMapper;
import com.blog.infrastructure.entity.Post;
import com.blog.infrastructure.entity.User;
import com.blog.infrastructure.repository.Auth.LoginRepository;
import com.blog.infrastructure.repository.Posts.PostRepository;
import com.blog.models.dto.in.Posts.CreatePostRequestDTO;
import com.blog.models.dto.out.Posts.PostResponseDTO;

@Service
public class PostService {
    private static final long MAX_IMAGE_SIZE_BYTES = 5 * 1024 * 1024;
    private static final Map<String, String> ALLOWED_IMAGE_TYPES = Map.of(
            "image/jpeg", ".jpg",
            "image/png", ".png",
            "image/gif", ".gif",
            "image/webp", ".webp");

    private PostRepository postRepository;
    private PostMapper postMapper;
    private LoginRepository loginRepository;
    private String uploadDir;

    public PostService(PostRepository postRepository,PostMapper postMapper,LoginRepository loginRepository,
            @Value("${upload.dir:uploads}") String uploadDir){
        this.postRepository=postRepository;
        this.postMapper=postMapper;
        this.loginRepository=loginRepository;
        this.uploadDir=uploadDir;
    }
    public PostResponseDTO[] getPosts(Long lastId){
        List<Post> posts = (lastId == null || lastId <= 0)
                ? postRepository.findTop10ByOrderByIdDesc()
                : postRepository.findTop10ByIdLessThanOrderByIdDesc(lastId);
        PostResponseDTO[] postResponseDTOs = new PostResponseDTO[posts.size()];
        for (int i = 0; i < posts.size(); i++) {
            postResponseDTOs[i] = postMapper.toResponseDTO(posts.get(i));
        }
        return postResponseDTOs;
    }
    public void createPost(CreatePostRequestDTO createPostRequestDTO,String username){
        String imageName = saveImage(createPostRequestDTO.image());
        User user = loginRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Post post = postMapper.toEntity(createPostRequestDTO,imageName,user.getId(),user.getUsername());
        postRepository.save(post);
    }
    private String saveImage(MultipartFile image){
        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Post image is required");
        }
        if (image.getSize() > MAX_IMAGE_SIZE_BYTES) {
            throw new IllegalArgumentException("Post image must not exceed 5MB");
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
            throw new IllegalStateException("Could not save post image", exception);
        }
        return imageName;
    }
}
