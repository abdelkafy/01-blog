package com.blog.models.dto.in.Posts;

import java.io.File;

public record CreateCommentRequestDTO(Long postId,String content,File image) {
}
