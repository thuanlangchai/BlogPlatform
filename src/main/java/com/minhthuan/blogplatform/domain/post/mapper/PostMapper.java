package com.minhthuan.blogplatform.domain.post.mapper;

import com.minhthuan.blogplatform.domain.post.dto.PostResponse;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PostMapper {
    @Mapping(target = "thumbnailUrl", source = "image.url")
    PostSummaryResponse toPostSummaryResponse(Post post);

    @Mapping(target = "thumbnailUrl", source = "image.url")
    PostResponse toPostResponse(Post post);
}
