package com.minhthuan.blogplatform.domain.user.controller;

import com.minhthuan.blogplatform.domain.user.dto.ChangePasswordRequest;
import com.minhthuan.blogplatform.domain.user.dto.UserUpdateRequest;
import com.minhthuan.blogplatform.domain.user.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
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

    @PutMapping("/me")
    public ResponseEntity<?> updateMe(HttpServletRequest request, @RequestBody UserUpdateRequest userUpdateRequest) {
        return ResponseEntity.ok(userService.updateMe(request, userUpdateRequest));
    }

    @PutMapping("/me/password")
    public ResponseEntity<?> changePassword(HttpServletRequest request, @RequestBody ChangePasswordRequest changePasswordRequest) {
        return ResponseEntity.ok(userService.changePassword(request, changePasswordRequest));
    }


}
