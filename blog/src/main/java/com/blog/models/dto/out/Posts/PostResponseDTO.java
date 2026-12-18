package com.blog.models.dto.out.Posts;

public record PostResponseDTO(int id,String title,String content,String image,String Author,long likes,boolean likedByMe){

}