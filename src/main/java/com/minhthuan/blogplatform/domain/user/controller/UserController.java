package com.minhthuan.blogplatform.domain.user.controller;

import com.minhthuan.blogplatform.domain.user.dto.ChangePasswordRequest;
import com.minhthuan.blogplatform.domain.user.dto.UserUpdateRequest;
import com.minhthuan.blogplatform.domain.user.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * UserController handles user-related API endpoints for user management.
 * It provides endpoints to retrieve user information, update user details,
 * change passwords, and manage bookmarks.
 * @author Minh Thuan
 * @version 1.0
 * @since 2024-06-15
 */

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "User Controller", description = "User api for user management")
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<?> getMe(HttpServletRequest request) {
        return ResponseEntity.ok(userService.getMe(request));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<?> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @GetMapping("/me/bookmarks")
    public ResponseEntity<?> getBookmarksByMe(HttpServletRequest request, @RequestParam(defaultValue = "0") int page,
                                              @RequestParam(defaultValue = "2") int size) {
        return ResponseEntity.ok(userService.getBookmarksByMe(request, page, size));
    }

    @GetMapping("/me/notifications")
    public ResponseEntity<?> getNotificationsByMe(HttpServletRequest request, @RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "2") int size) {
        return ResponseEntity.ok(userService.getNotificationsByMe(request, page, size));
    }

    @PutMapping("/me")
    public ResponseEntity<?> updateMe(HttpServletRequest request, @RequestBody UserUpdateRequest userUpdateRequest) {
        return ResponseEntity.ok(userService.updateMe(request, userUpdateRequest));
    }

    @PutMapping("/me/password")
    public ResponseEntity<?> changePassword(HttpServletRequest request, @RequestBody ChangePasswordRequest changePasswordRequest) {
        return ResponseEntity.ok(userService.changePassword(request, changePasswordRequest));
    }

    @PatchMapping("/me/notifications/{notificationId}/read")
    public ResponseEntity<?> updateNotificationReadStatus(@PathVariable Long notificationId, HttpServletRequest request) {
        return ResponseEntity.ok(userService.updateNotificationReadStatus(notificationId, request));
    }

}
