package com.minhthuan.blogplatform.domain.post.mapper;

import com.minhthuan.blogplatform.domain.category.dto.CategoryResponse;
import com.minhthuan.blogplatform.domain.category.mapper.CategoryMapper;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post.repository.PostRepository;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import com.minhthuan.blogplatform.domain.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PostMapperCustom {
    private final PostMapper postMapper;
    private final PostRepository postRepository;
    private final UserMapper userMapper;
    private final CategoryMapper categoryMapper;

    public PostSummaryResponse toPostSummaryResponse(Post post) {
        PostSummaryResponse postSummaryResponse = postMapper.toPostSummaryResponse(post);

        PublicUserResponse author = userMapper.toPublicUserResponse(post.getUser());
        author.setPostCount(postRepository.countPostByUserId(post.getUser().getId()));
        postSummaryResponse.setAuthor(author);

        CategoryResponse categoryResponse = categoryMapper.toCategoryResponse(post.getCategory());
        categoryResponse.setPostCount(postRepository.countPostByCategoryId(post.getCategory().getId()));
        postSummaryResponse.setCategory(categoryResponse);

        return  postSummaryResponse;
    }

}
