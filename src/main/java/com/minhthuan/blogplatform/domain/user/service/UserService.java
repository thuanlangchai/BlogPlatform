package com.minhthuan.blogplatform.domain.user.service;

import com.minhthuan.blogplatform.domain.notification.dto.NotificationResponse;
import com.minhthuan.blogplatform.domain.post.dto.PostSummaryResponse;
import com.minhthuan.blogplatform.domain.user.dto.ChangePasswordRequest;
import com.minhthuan.blogplatform.domain.user.dto.PublicUserResponse;
import com.minhthuan.blogplatform.domain.user.dto.UserResponse;
import com.minhthuan.blogplatform.domain.user.dto.UserUpdateRequest;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;


import java.util.Optional;

public interface UserService {
    void save(User user);
    Optional<User> findByEmail(String email);
    ApiResponse<UserResponse> getMe(HttpServletRequest request);
    ApiResponse<UserResponse> updateMe(HttpServletRequest request, UserUpdateRequest userUpdateRequest);
    ApiResponse<?> changePassword(HttpServletRequest request, ChangePasswordRequest changePasswordRequest);
    ApiResponse<PublicUserResponse> getUserById(Long userId);
    Page<PostSummaryResponse> getBookmarksByMe(HttpServletRequest request, int page, int size);
    Page<NotificationResponse> getNotificationsByMe(HttpServletRequest request, int page, int size);
    ApiResponse<NotificationResponse> updateNotificationReadStatus(Long notificationId, HttpServletRequest request);
}
