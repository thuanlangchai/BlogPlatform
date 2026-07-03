package com.minhthuan.blogplatform.domain.post.service.impl;


import com.minhthuan.blogplatform.domain.post.dto.CategoryPostCount;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.dto.UserPostCount;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post.mapper.PostMapper;
import com.minhthuan.blogplatform.domain.post.mapper.PostMapperAssembler;
import com.minhthuan.blogplatform.domain.post.repository.PostRepository;
import com.minhthuan.blogplatform.domain.post.service.PostService;
import com.minhthuan.blogplatform.response.ApiResponse;
import com.minhthuan.blogplatform.security.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService {
    private  final PostRepository postRepository;
    private final PostMapperAssembler postMapperAssembler;
    private final JwtUtils jwtUtils;
    private final PostMapper postMapper;

    @Override
    public Page<PostSummaryResponse> getAllPostSummary(int page, int size, HttpServletRequest request) {
        String token = jwtUtils.getTokenFromHeader(request);
        List<?> roles = jwtUtils.extractRoles(token);

        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Post> postPage = null;

        if (roles.contains("ADMIN")) {
            postPage = postRepository.findAll(pageable);
        } else {
            postPage = postRepository.findAllPostPublished(pageable);
        }

        Map<Long, Long> postCountByUserId = countPostByUserId(postPage);
        Map<Long, Long> postCountByCategoryId = countPostByCategoryId(postPage);
        return postPage.map(
                post -> postMapperAssembler.toBasePostResponse(
                        postMapper.toPostSummaryResponse(post),
                        post,
                        postCountByUserId.get(post.getUser().getId()),
                        postCountByCategoryId.get(post.getCategory().getId())
                )
        );
    }

    @Override
    public ApiResponse<List<PostSummaryResponse>> getPostsTrending() {
        List<Post> trendingPosts = postRepository.getPostsTrending(
                Instant.now().minus(7, ChronoUnit.DAYS),
                PageRequest.of(0, 3)
        );
        Map<Long, Long> postCountByUserId = countPostByUserId(trendingPosts);
        Map<Long, Long> postCountByCategoryId = countPostByCategoryId(trendingPosts);
        List<PostSummaryResponse> postSummaryResponses = trendingPosts.stream()
                .map(post -> postMapperAssembler.toBasePostResponse(
                        postMapper.toPostSummaryResponse(post),
                        post,
                        postCountByUserId.get(post.getUser().getId()),
                        postCountByCategoryId.get(post.getCategory().getId())
                ))
                .toList();
        return new ApiResponse<>("Trending posts retrieved successfully", postSummaryResponses);
    }

    public Map<Long, Long> countPostByUserId(Iterable<Post> postPage) {
        Set<Long> userIds = new HashSet<>();
        postPage.forEach(post -> {
            if (post.getUser() != null) {
                userIds.add(post.getUser().getId());
            }
        });
        return postRepository.getAllCountPostByUserId(userIds)
                .stream()
                .collect(Collectors.toMap(
                        UserPostCount::userId,
                        UserPostCount::postCount
                ));
    }

    public Map<Long, Long> countPostByCategoryId(Iterable<Post> postPage) {
        Set<Long> categoryIds = new HashSet<>();
        postPage.forEach(post -> {
            if (post.getCategory() != null) {
                categoryIds.add(post.getCategory().getId());
            }
        });
        return postRepository.getAllCountPostByCategoryId(categoryIds)
                .stream()
                .collect(Collectors.toMap(
                        CategoryPostCount::categoryId,
                        CategoryPostCount::postCount
                ));
    }
}
