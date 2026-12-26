package com.minhthuan.blogplatform.domain.post.service.impl;


import com.minhthuan.blogplatform.domain.bookmark.repository.BookmarkRepository;
import com.minhthuan.blogplatform.domain.comment.dto.CommentCountResponse;
import com.minhthuan.blogplatform.domain.comment.repository.CommentRepository;
import com.minhthuan.blogplatform.domain.like.repository.LikeRepository;
import com.minhthuan.blogplatform.domain.post.dto.CategoryPostCount;
import com.minhthuan.blogplatform.domain.post.dto.PostResponse;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.dto.UserPostCount;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post.mapper.PostMapper;
import com.minhthuan.blogplatform.domain.post.mapper.PostMapperAssembler;
import com.minhthuan.blogplatform.domain.post.redis.PostRedisService;
import com.minhthuan.blogplatform.domain.post.repository.PostRepository;
import com.minhthuan.blogplatform.domain.post.service.PostService;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.repository.UserRepository;
import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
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
import org.springframework.transaction.annotation.Transactional;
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
    private final PostRepository postRepository;
    private final PostMapperAssembler postMapperAssembler;
    private final JwtUtils jwtUtils;
    private final PostMapper postMapper;
    private final CommentRepository commentRepository;
    private final LikeRepository likeRepository;
    private final BookmarkRepository bookmarkRepository;
    private final UserRepository userRepository;
    private final PostRedisService postRedisService;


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

    @Override
    @Transactional
    public ApiResponse<PostResponse> getPostBySlug(String slug, HttpServletRequest request) {
        User user = userRepository.findById(jwtUtils.extractUserId(request))
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
        Post post = postRepository.findBySlug(slug)
                .orElseThrow(() -> new CustomerException(ErrorCode.NOT_FOUND));

        Integer viewCount = postRedisService.getPostBySlug(slug);
        if (viewCount == null) {
            postRedisService.savePostBySlug(slug);
        }

        PostResponse postResponse = toPostResponse(post, user);
        return new ApiResponse<>("Post retrieved successfully", postResponse);
    }

    @Override
    public Page<PostResponse> getMyPosts(int page, int size, HttpServletRequest request) {
        Long userId = jwtUtils.extractUserId(request);
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Post> postPage = postRepository.findAllByUserId(userId, pageable);
        return toPostResponsePage(postPage, userId);
    }

    @Override
    public void updatePost() {
        Post post = postRepository.findById(1L)
                .orElseThrow(() -> new CustomerException(ErrorCode.NOT_FOUND));
        post.setTitle("Updated Title");
        postRepository.save(post);
    }

    @Override
    public void createPost() {
        User user = userRepository.findById(1L)
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
        Post post = new Post();
        post.setTitle("New Post");
        post.setContent("This is a new post.");
        post.setUser(user);
        postRepository.save(post);
    }


    private Page<PostResponse> toPostResponsePage(Page<Post> postPage, Long userId) {
        Map<Long, Boolean> likedByMeMap = postRepository.findPostsLikedByUserId(userId)
                .stream()
                .collect(Collectors.toMap(Post::getId, post -> true));

        Map<Long, Boolean> bookmarkedByMeMap = postRepository.findPostsBookmarkedByUserId(userId)
                .stream()
                .collect(Collectors.toMap(Post::getId, post -> true));

        Map<Long, Long> postCountByUserId = countPostByUserId(postPage);
        Map<Long, Long> postCountByCategoryId = countPostByCategoryId(postPage);
        Map<Long, Long> commentCountByPostId = countCommentByPostId(postPage);
        return postPage
                .map(post -> {
                            PostResponse postResponse = postMapperAssembler.toBasePostResponse(
                                    postMapper.toPostResponse(post),
                                    post,
                                    postCountByUserId.get(post.getUser().getId()),
                                    postCountByCategoryId.get(post.getCategory().getId())
                            );
                            postResponse.setLikeByMe(likedByMeMap.getOrDefault(post.getId(), false));
                            postResponse.setBookmarkedByMe(bookmarkedByMeMap.getOrDefault(post.getId(), false));
                            int commentCount = commentCountByPostId.getOrDefault(post.getId(), 0L).intValue();
                            postResponse.setCommentCount(commentCount);
                            return postResponse;
                        }
                );
    }

    private PostResponse toPostResponse(Post post, User user) {
        boolean isLikedByMe = likeRepository.existsByUserAndPost(user, post);
        boolean isLikedByBookmark = bookmarkRepository.existsByUserAndPost(user, post);
        int commentCount = commentRepository.countByPostId(post.getId());
        PostResponse postResponse = postMapperAssembler.toBasePostResponse(
                postMapper.toPostResponse(post),
                post,
                postRepository.countByUserId(post.getUser().getId()),
                postRepository.countByCategoryId(post.getCategory().getId())
        );
        postResponse.setCommentCount(commentCount);
        postResponse.setLikeByMe(isLikedByMe);
        postResponse.setBookmarkedByMe(isLikedByBookmark);
        return postResponse;
    }

    public Map<Long, Long> countCommentByPostId(Iterable<Post> postPage) {
        Set<Long> postIds = new HashSet<>();
        postPage.forEach(post -> postIds.add(post.getId()));
        return commentRepository.countCommentsByPostIdIn(postIds)
                .stream()
                .collect(Collectors.toMap(
                        CommentCountResponse::postId,
                        CommentCountResponse::commentCount
                ));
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
