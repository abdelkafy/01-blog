package com.blog.core.service.Post;

import java.util.List;

import org.springframework.stereotype.Service;

import com.blog.core.mappers.Posts.CommentMapper;
import com.blog.infrastructure.entity.Comment;
import com.blog.infrastructure.entity.User;
import com.blog.infrastructure.repository.Auth.LoginRepository;
import com.blog.infrastructure.repository.Posts.CommentRepository;
import com.blog.infrastructure.repository.Posts.PostRepository;
import com.blog.models.dto.in.Posts.CreateCommentRequestDTO;
import com.blog.models.dto.out.Posts.CommentResponseDTO;

@Service
public class CommentService {
    private CommentRepository commentRepository;
    private CommentMapper commentMapper;
    private PostRepository postRepository;
    private LoginRepository loginRepository;
    private ImageService imageService;
    public CommentService(CommentRepository commentRepository,CommentMapper commentMapper,
            PostRepository postRepository,LoginRepository loginRepository,ImageService imageService){
        this.commentRepository=commentRepository;
        this.commentMapper=commentMapper;
        this.postRepository=postRepository;
        this.loginRepository=loginRepository;
        this.imageService=imageService;
    }
    public void CreateComment(CreateCommentRequestDTO createCommentRequestDTO,String username){
        if (createCommentRequestDTO.content() == null || createCommentRequestDTO.content().isBlank()) {
            throw new IllegalArgumentException("Comment content is required");
        }
        checkPostExists(createCommentRequestDTO.postId());
        String imageName = null;
        if (createCommentRequestDTO.image() != null && !createCommentRequestDTO.image().isEmpty()) {
            imageName = imageService.saveImage(createCommentRequestDTO.image(),"Comment");
        }
        User user = loginRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Comment comment=commentMapper.toEntity(createCommentRequestDTO,imageName,user.getId(),user.getUsername());
        commentRepository.save(comment);
    }
    public CommentResponseDTO[] getComments(Long postId){
        checkPostExists(postId);
        List<Comment> comments = commentRepository.findByPostIdOrderByIdAsc(postId);
        CommentResponseDTO[] commentResponseDTOs = new CommentResponseDTO[comments.size()];
        for (int i = 0; i < comments.size(); i++) {
            commentResponseDTOs[i] = commentMapper.toResponseDTO(comments.get(i));
        }
        return commentResponseDTOs;
    }
    private void checkPostExists(Long postId){
        if (postId == null || !postRepository.existsById(postId)) {
            throw new IllegalArgumentException("Post not found");
        }
    }
}
