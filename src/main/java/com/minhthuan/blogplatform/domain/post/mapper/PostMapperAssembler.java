package com.minhthuan.blogplatform.domain.post.mapper;

import com.minhthuan.blogplatform.domain.category.dto.CategoryResponse;
import com.minhthuan.blogplatform.domain.category.mapper.CategoryMapper;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import com.minhthuan.blogplatform.domain.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class PostMapperAssembler {
    private final PostMapper postMapper;
    private final UserMapper userMapper;
    private final CategoryMapper categoryMapper;

    public PostSummaryResponse toPostSummaryResponse(Post post, Map<Long, Long> countPostByUserId, Map<Long, Long> countPostByCategoryId) {
        PostSummaryResponse postSummaryResponse = postMapper.toPostSummaryResponse(post);

        PublicUserResponse author = userMapper.toPublicUserResponse(post.getUser());
        author.setPostCount(countPostByUserId.get(post.getUser().getId()));
        postSummaryResponse.setAuthor(author);

        CategoryResponse categoryResponse = categoryMapper.toCategoryResponse(post.getCategory());
        categoryResponse.setPostCount(countPostByCategoryId.get(post.getUser().getId()));
        postSummaryResponse.setCategory(categoryResponse);

        return  postSummaryResponse;
    }

}
