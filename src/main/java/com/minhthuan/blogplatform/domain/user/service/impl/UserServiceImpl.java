package com.minhthuan.blogplatform.domain.user.service.impl;

import com.minhthuan.blogplatform.domain.bookmark.repository.BookmarkRepository;
import com.minhthuan.blogplatform.domain.category.mapper.CategoryMapper;
import com.minhthuan.blogplatform.domain.notification.dto.NotificationResponse;
import com.minhthuan.blogplatform.domain.notification.entity.Notification;
import com.minhthuan.blogplatform.domain.notification.mapper.NotificationMapper;
import com.minhthuan.blogplatform.domain.notification.repository.NotificationRepository;
import com.minhthuan.blogplatform.domain.post.dto.CategoryPostCount;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.post.dto.UserPostCount;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post.mapper.PostMapper;
import com.minhthuan.blogplatform.domain.post.mapper.PostMapperAssembler;
import com.minhthuan.blogplatform.domain.post.repository.PostRepository;
import com.minhthuan.blogplatform.domain.user.dto.ChangePasswordRequest;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.dto.UserUpdateRequest;
import com.minhthuan.blogplatform.domain.user.entity.Status;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.mapper.UserMapper;
import com.minhthuan.blogplatform.domain.user.repository.UserRepository;
import com.minhthuan.blogplatform.domain.user.service.UserService;
import com.minhthuan.blogplatform.exception.CustomerException;
import com.minhthuan.blogplatform.exception.ErrorCode;
import com.minhthuan.blogplatform.response.ApiResponse;
import com.minhthuan.blogplatform.security.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PostRepository postRepository;
    private final PostMapperAssembler postMapperAssembler;
    private final BookmarkRepository bookmarkRepository;
    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    @Override
    public void save(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new CustomerException(ErrorCode.USERNAME_ALREADY_EXISTS);
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new CustomerException(ErrorCode.EMAIL_ALREADY_EXISTS);
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setStatus(Status.ACTIVE);
        user.setCreatedAt(Instant.now());
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public ApiResponse<UserResponse> getMe(HttpServletRequest request) {
        User user = getCurrentUser(request);
        UserResponse userResponse = userMapper.toUserResponse(user);
        return new ApiResponse<>("User retrieved successfully", userResponse);
    }

    @Override
    public ApiResponse<UserResponse> updateMe(HttpServletRequest request, UserUpdateRequest userUpdateRequest) {
        User user = getCurrentUser(request);
        userMapper.updateUserFromDto(userUpdateRequest, user);
        user.setUpdatedAt(Instant.now());
        userRepository.save(user);
        UserResponse userResponse = userMapper.toUserResponse(user);
        return new ApiResponse<>("User updated successfully", userResponse);
    }

    @Override
    public ApiResponse<?> changePassword(HttpServletRequest request, ChangePasswordRequest changePasswordRequest) {
        User user = getCurrentUser(request);
        if (passwordEncoder.matches(changePasswordRequest.getCurrentPassword(), user.getPassword())) {
            user.setPassword(passwordEncoder.encode(changePasswordRequest.getNewPassword()));
            user.setUpdatedAt(Instant.now());
            userRepository.save(user);
            return new ApiResponse<>("Password changed successfully", null);
        }
        throw new CustomerException(ErrorCode.PASSWORD_MISMATCH);
    }

    @Transactional(readOnly = true)
    @Override
    public ApiResponse<PublicUserResponse> getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
        Long postCount = postRepository.countByUserId(userId);
        PublicUserResponse userResponse = userMapper.toPublicUserResponse(user);
        userResponse.setPostCount(postCount);
        return new ApiResponse<>("User retrieved successfully", userResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PostSummaryResponse> getBookmarksByMe(HttpServletRequest request, int page, int size) {
        User user = getCurrentUser(request);
        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Post> postPage = bookmarkRepository.findPostsByUser(user, pageable);
        Set<Long> userIds = postPage.stream()
                .map(post -> post.getUser().getId())
                .collect(Collectors.toSet());
        Set<Long> categoryIds = postPage.stream()
                .map(post -> post.getCategory().getId())
                .collect(Collectors.toSet());
        Map<Long, Long> countPostByUserId = countPostByUserId(userIds);
        Map<Long, Long> countPostByCategoryId = countPostByCategoryId(categoryIds);
        return postPage
                .map(post -> postMapperAssembler.toPostSummaryResponse(
                        post,
                        countPostByUserId.get(post.getUser().getId()),
                        countPostByCategoryId.get(post.getCategory().getId())
                        ));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getNotificationsByMe(HttpServletRequest request, int page, int size) {
        Long userId = jwtUtils.extractUserId(request);
        Pageable pageable = PageRequest.of(page, size);
        Page<Notification> notificationPage = notificationRepository.findByRecipientId(userId, pageable);
        return notificationPage
                .map(notificationMapper::toNotificationResponse);
    }

    @Override
    public ApiResponse<NotificationResponse> updateNotificationReadStatus(Long notificationId, HttpServletRequest request) {
        Long userId = jwtUtils.extractUserId(request);
        Notification notification = notificationRepository.findById(notificationId)
                                        .orElseThrow(() -> new CustomerException(ErrorCode.NOT_FOUND));
        if (!userId.equals(notification.getRecipient().getId())) {
            throw new CustomerException(ErrorCode.FORBIDDEN);
        }
        notification.setRead(true);
        notificationRepository.save(notification);
        NotificationResponse notificationResponse = notificationMapper.toNotificationResponse(notification);
        return new ApiResponse<>("Notification read status updated successfully", notificationResponse);
    }

    private User getCurrentUser(HttpServletRequest request) {
        Long userId = jwtUtils.extractUserId(request);
        return userRepository.findById(userId)
                .orElseThrow(() -> new CustomerException(ErrorCode.USER_NOT_FOUND));
    }

    private Map<Long, Long> countPostByCategoryId(Set<Long> categoryIds) {
        return postRepository.getAllCountPostByCategoryId(categoryIds)
                .stream()
                .collect(Collectors.toMap(
                        CategoryPostCount::categoryId,
                        CategoryPostCount::postCount
                ));
    }

    private Map<Long, Long> countPostByUserId(Set<Long> userIds) {
        return postRepository.getAllCountPostByUserId(userIds)
                .stream()
                .collect(Collectors.toMap(
                        UserPostCount::userId,
                        UserPostCount::postCount
                ));
    }

}
