package com.minhthuan.blogplatform.domain.post.mapper;

import com.minhthuan.blogplatform.domain.category.dto.CategoryResponse;
import com.minhthuan.blogplatform.domain.category.mapper.CategoryMapper;
import com.minhthuan.blogplatform.domain.post.dto.BasePostResponse;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import com.minhthuan.blogplatform.domain.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PostMapperAssembler {
    private final PostMapper postMapper;
    private final UserMapper userMapper;
    private final CategoryMapper categoryMapper;


    public <T extends BasePostResponse> T toBasePostResponse(T response, Post post, Long countPostByUserId, Long countPostByCategoryId) {

        PublicUserResponse author = userMapper.toPublicUserResponse(post.getUser());
        author.setPostCount(countPostByUserId);
        response.setAuthor(author);

        CategoryResponse categoryResponse = categoryMapper.toCategoryResponse(post.getCategory());
        categoryResponse.setPostCount(countPostByCategoryId);
        response.setCategory(categoryResponse);

        return response;
    }


}
