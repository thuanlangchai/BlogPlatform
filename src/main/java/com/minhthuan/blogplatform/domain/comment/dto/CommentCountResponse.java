package com.minhthuan.blogplatform.domain.comment.dto;


public record CommentCountResponse(
        Long postId,
        Long commentCount
) {
}
