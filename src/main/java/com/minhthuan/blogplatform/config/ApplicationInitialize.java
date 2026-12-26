package com.minhthuan.blogplatform.config;

import com.minhthuan.blogplatform.domain.bookmark.entity.Bookmark;
import com.minhthuan.blogplatform.domain.bookmark.repository.BookmarkRepository;
import com.minhthuan.blogplatform.domain.category.entity.Category;
import com.minhthuan.blogplatform.domain.category.repository.CategoryRepository;
import com.minhthuan.blogplatform.domain.comment.entity.Comment;
import com.minhthuan.blogplatform.domain.comment.repository.CommentRepository;
import com.minhthuan.blogplatform.domain.image.entity.Image;
import com.minhthuan.blogplatform.domain.image.repository.ImageRepository;
import com.minhthuan.blogplatform.domain.like.entity.Like;
import com.minhthuan.blogplatform.domain.like.repository.LikeRepository;
import com.minhthuan.blogplatform.domain.notification.entity.Notification;
import com.minhthuan.blogplatform.domain.notification.entity.Type;
import com.minhthuan.blogplatform.domain.notification.repository.NotificationRepository;
import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post.entity.Status;
import com.minhthuan.blogplatform.domain.post.repository.PostRepository;
import com.minhthuan.blogplatform.domain.post_tags.entity.PostTags;
import com.minhthuan.blogplatform.domain.post_tags.key.PostTagsId;
import com.minhthuan.blogplatform.domain.post_tags.repository.PostTagsRepository;
import com.minhthuan.blogplatform.domain.role.entity.Role;
import com.minhthuan.blogplatform.domain.role.repository.RoleRepository;
import com.minhthuan.blogplatform.domain.tags.entity.Tags;
import com.minhthuan.blogplatform.domain.tags.repository.TagsRepository;
import com.minhthuan.blogplatform.domain.user.entity.User;
import com.minhthuan.blogplatform.domain.user.repository.UserRepository;
import com.minhthuan.blogplatform.domain.user_role.entity.UserRole;
import com.minhthuan.blogplatform.domain.user_role.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.Instant;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class ApplicationInitialize implements ApplicationRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRoleRepository userRoleRepository;
    private final CategoryRepository categoryRepository;
    private final TagsRepository tagsRepository;
    private final ImageRepository imageRepository;
    private final PostRepository postRepository;
    private final PostTagsRepository postTagsRepository;
    private final CommentRepository commentRepository;
    private final LikeRepository likeRepository;
    private final BookmarkRepository bookmarkRepository;
    private final NotificationRepository notificationRepository;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        List<Role> roles = roleRepository.findAll();
        if (roles.isEmpty()) {
            initializeRoles();
            log.warn("Đã khởi tạo dữ liệu roles");
        }
        List<User> users = userRepository.findAll();
        if (users.isEmpty()) {
            initializeUsers();
            log.warn("Đã khởi tạo dữ liệu user");
        }

        List<UserRole> userRoles = userRoleRepository.findAll();
        if (userRoles.isEmpty()) {
            initializeUserRoles();
            log.warn("Đã khởi tạo dữ liệu user_roles");
        }

        if (categoryRepository.findAll().isEmpty()) {
            initializeCategories();
            log.warn("Đã khởi tạo dữ liệu categories");
        }
        if (tagsRepository.findAll().isEmpty()) {
            initializeTags();
            log.warn("Đã khởi tạo dữ liệu tags");
        }
        if (imageRepository.findAll().isEmpty()) {
            initializeImages();
            log.warn("Đã khởi tạo dữ liệu images");
        }
        initializeUserAvatars();
        if (postRepository.findAll().isEmpty()) {
            initializePosts();
            log.warn("Đã khởi tạo dữ liệu posts");
        }
        if (postTagsRepository.findAll().isEmpty()) {
            initializePostTags();
            log.warn("Đã khởi tạo dữ liệu post_tags");
        }
        if (commentRepository.findAll().isEmpty()) {
            initializeComments();
            log.warn("Đã khởi tạo dữ liệu comments");
        }
        if (likeRepository.findAll().isEmpty()) {
            initializeLikes();
            log.warn("Đã khởi tạo dữ liệu likes");
        }
        if (bookmarkRepository.findAll().isEmpty()) {
            initializeBookmarks();
            log.warn("Đã khởi tạo dữ liệu bookmarks");
        }
        if (notificationRepository.findAll().isEmpty()) {
            initializeNotifications();
            log.warn("Đã khởi tạo dữ liệu notifications");
        }
    }

    private void initializeUserRoles() {
        userRoleRepository.saveAll(List.of(
                UserRole.builder()
                        .createdDate(Instant.now())
                        .user(userRepository.findByUsername("admin").orElseThrow())
                        .roles(roleRepository.findByName("ADMIN").orElseThrow())
                        .build(),
                UserRole.builder()
                        .createdDate(Instant.now())
                        .user(userRepository.findByUsername("author").orElseThrow())
                        .roles(roleRepository.findByName("AUTHOR").orElseThrow())
                        .build(),
                UserRole.builder()
                        .createdDate(Instant.now())
                        .user(userRepository.findByUsername("user").orElseThrow())
                        .roles(roleRepository.findByName("USER").orElseThrow())
                        .build()
        ));
    }

    private void initializeRoles() {
        roleRepository.saveAll(List.of(
                Role.builder()
                        .name("USER")
                        .description("Người dùng đăng ký")
                        .build(),
                Role.builder()
                        .name("AUTHOR")
                        .description("Được phép viết bài")
                        .build(),
                Role.builder()
                        .name("ADMIN")
                        .description("Quản trị viên")
                        .build()));
    }

    private void initializeUsers() {
        String password = passwordEncoder.encode("password1!");
        userRepository.saveAll(List.of(
                User.builder()
                        .username("admin")
                        .email("admin@gmail.com")
                        .password(password)
                        .fullName("Admin")
                        .bio("Admin")
                        .createdAt(Instant.now())
                        .updatedAt(Instant.now())
                        .build(),
                User.builder()
                        .username("author")
                        .email("author@gmail.com")
                        .password(password)
                        .fullName("Author")
                        .bio("Author")
                        .createdAt(Instant.now())
                        .updatedAt(Instant.now())
                        .build(),
                User.builder()
                        .username("user")
                        .email("user@gmail.com")
                        .password(password)
                        .fullName("user")
                        .bio("User")
                        .createdAt(Instant.now())
                        .updatedAt(Instant.now())
                        .build()
        ));
    }

    private void initializeCategories() {
        categoryRepository.saveAll(List.of(
                Category.builder().name("Technology").slug("technology")
                        .description("Latest tech news, gadgets, and industry trends.").build(),
                Category.builder().name("Lifestyle").slug("lifestyle")
                        .description("Health, wellness, and everyday living tips.").build(),
                Category.builder().name("Travel").slug("travel")
                        .description("Destinations, itineraries, and travel guides.").build(),
                Category.builder().name("Programming").slug("programming")
                        .description("Tutorials and best practices for developers.").build(),
                Category.builder().name("Design").slug("design")
                        .description("UI/UX, visual design, and creative workflows.").build(),
                Category.builder().name("Business").slug("business")
                        .description("Entrepreneurship, startups, and career growth.").build()
        ));
    }

    private void initializeTags() {
        tagsRepository.saveAll(List.of(
                Tags.builder().name("JavaScript").slug("javascript").build(),
                Tags.builder().name("React").slug("react").build(),
                Tags.builder().name("Spring Boot").slug("spring-boot").build(),
                Tags.builder().name("Tailwind CSS").slug("tailwind-css").build(),
                Tags.builder().name("Docker").slug("docker").build(),
                Tags.builder().name("MySQL").slug("mysql").build(),
                Tags.builder().name("JWT").slug("jwt").build(),
                Tags.builder().name("UI/UX").slug("ui-ux").build(),
                Tags.builder().name("Vietnam").slug("vietnam").build(),
                Tags.builder().name("Productivity").slug("productivity").build(),
                Tags.builder().name("API Design").slug("api-design").build(),
                Tags.builder().name("Testing").slug("testing").build(),
                Tags.builder().name("DevOps").slug("devops").build(),
                Tags.builder().name("Startup").slug("startup").build(),
                Tags.builder().name("Remote Work").slug("remote-work").build()
        ));
    }

    private void initializeImages() {
        User admin = userRepository.findByUsername("admin").orElseThrow();
        User author = userRepository.findByUsername("author").orElseThrow();
        User user = userRepository.findByUsername("user").orElseThrow();
        Instant now = Instant.now();

        imageRepository.saveAll(List.of(
                Image.builder()
                        .url("https://i.pravatar.cc/300?u=admin")
                        .fileName("admin-avatar.jpg")
                        .mimeType("image/jpeg")
                        .sizeBytes(125_000L)
                        .user(admin)
                        .createdAt(now)
                        .build(),
                Image.builder()
                        .url("https://i.pravatar.cc/300?u=author")
                        .fileName("author-avatar.jpg")
                        .mimeType("image/jpeg")
                        .sizeBytes(118_000L)
                        .user(author)
                        .createdAt(now)
                        .build(),
                Image.builder()
                        .url("https://i.pravatar.cc/300?u=user")
                        .fileName("user-avatar.jpg")
                        .mimeType("image/jpeg")
                        .sizeBytes(112_000L)
                        .user(user)
                        .createdAt(now)
                        .build(),
                Image.builder()
                        .url("https://picsum.photos/seed/spring-boot/800/400")
                        .fileName("spring-boot-thumb.jpg")
                        .mimeType("image/jpeg")
                        .sizeBytes(245_000L)
                        .user(author)
                        .createdAt(now)
                        .build(),
                Image.builder()
                        .url("https://picsum.photos/seed/react-19/800/400")
                        .fileName("react-19-thumb.jpg")
                        .mimeType("image/jpeg")
                        .sizeBytes(238_000L)
                        .user(author)
                        .createdAt(now)
                        .build(),
                Image.builder()
                        .url("https://picsum.photos/seed/da-nang/800/400")
                        .fileName("da-nang-thumb.jpg")
                        .mimeType("image/jpeg")
                        .sizeBytes(256_000L)
                        .user(author)
                        .createdAt(now)
                        .build()
        ));
    }

    private void initializeUserAvatars() {
        User admin = userRepository.findByUsername("admin").orElseThrow();
        User author = userRepository.findByUsername("author").orElseThrow();
        User user = userRepository.findByUsername("user").orElseThrow();

        if (admin.getAvatar() != null) {
            return;
        }

        List<Image> images = imageRepository.findAll();
        if (images.size() < 3) {
            return;
        }

        admin.setAvatar(images.get(0));
        author.setAvatar(images.get(1));
        user.setAvatar(images.get(2));
        userRepository.saveAll(List.of(admin, author, user));
    }

    private void initializePosts() {
        User author = userRepository.findByUsername("author").orElseThrow();
        User user = userRepository.findByUsername("user").orElseThrow();
        Category programming = findCategoryBySlug("programming");
        Category technology = findCategoryBySlug("technology");
        Category travel = findCategoryBySlug("travel");
        Category design = findCategoryBySlug("design");
        Category business = findCategoryBySlug("business");
        List<Image> images = imageRepository.findAll();
        Image springThumb = images.size() > 3 ? images.get(3) : null;
        Image reactThumb = images.size() > 4 ? images.get(4) : null;
        Image travelThumb = images.size() > 5 ? images.get(5) : null;

        Instant now = Instant.now();
        Instant weekAgo = now.minusSeconds(7 * 24 * 3600L);

        postRepository.saveAll(List.of(
                buildPost(
                        "Getting Started with Spring Boot 3",
                        "getting-started-spring-boot-3",
                        sampleContent("Spring Boot 3"),
                        programming,
                        user,
                        springThumb,
                        Status.PUBLISHED,
                        2840, 156, weekAgo, now),
                buildPost(
                        "Building REST APIs with JWT Authentication",
                        "rest-apis-jwt-authentication",
                        sampleContent("JWT Authentication"),
                        programming,
                        author,
                        springThumb,
                        Status.PUBLISHED,
                        1920, 98, weekAgo.plusSeconds(86400), now),
                buildPost(
                        "React 19 Features Every Developer Should Know",
                        "react-19-features",
                        sampleContent("React 19"),
                        technology,
                        user,
                        reactThumb,
                        Status.PUBLISHED,
                        3450, 210, weekAgo.plusSeconds(172800), now),
                buildPost(
                        "Tailwind CSS v4: What Changed",
                        "tailwind-css-v4-changes",
                        sampleContent("Tailwind CSS v4"),
                        design,
                        author,
                        reactThumb,
                        Status.PUBLISHED,
                        1670, 87, weekAgo.plusSeconds(259200), now),
                buildPost(
                        "10 Days in Da Nang: Complete Travel Guide",
                        "10-days-da-nang-travel-guide",
                        sampleContent("Da Nang travel"),
                        travel,
                        author,
                        travelThumb,
                        Status.PUBLISHED,
                        4200, 320, weekAgo.plusSeconds(345600), now),
                buildPost(
                        "Docker Compose for Local Development",
                        "docker-compose-local-development",
                        sampleContent("Docker Compose"),
                        programming,
                        user,
                        springThumb,
                        Status.PUBLISHED,
                        1560, 72, weekAgo.plusSeconds(432000), now),
                buildPost(
                        "Startup Funding Basics for Tech Founders",
                        "startup-funding-basics",
                        sampleContent("Startup funding"),
                        business,
                        author,
                        null,
                        Status.PUBLISHED,
                        540, 22, weekAgo.plusSeconds(518400), now),
                buildPost(
                        "Advanced JPA Relationships Explained",
                        "advanced-jpa-relationships",
                        sampleContent("JPA relationships"),
                        programming,
                        author,
                        null,
                        Status.DRAFT,
                        0, 0, null, now),
                buildPost(
                        "Building a Blog Platform: Architecture Overview",
                        "blog-platform-architecture-overview",
                        sampleContent("Blog platform architecture"),
                        technology,
                        user,
                        reactThumb,
                        Status.PUBLISHED,
                        890, 55, weekAgo.plusSeconds(604800), now)
        ));
    }

    private void initializePostTags() {
        Instant now = Instant.now();
        linkPostTag("getting-started-spring-boot-3", "spring-boot", now);
        linkPostTag("getting-started-spring-boot-3", "mysql", now);
        linkPostTag("rest-apis-jwt-authentication", "spring-boot", now);
        linkPostTag("rest-apis-jwt-authentication", "jwt", now);
        linkPostTag("rest-apis-jwt-authentication", "api-design", now);
        linkPostTag("react-19-features", "javascript", now);
        linkPostTag("react-19-features", "react", now);
        linkPostTag("tailwind-css-v4-changes", "tailwind-css", now);
        linkPostTag("tailwind-css-v4-changes", "ui-ux", now);
        linkPostTag("10-days-da-nang-travel-guide", "vietnam", now);
        linkPostTag("docker-compose-local-development", "docker", now);
        linkPostTag("docker-compose-local-development", "devops", now);
        linkPostTag("startup-funding-basics", "startup", now);
        linkPostTag("blog-platform-architecture-overview", "react", now);
        linkPostTag("blog-platform-architecture-overview", "spring-boot", now);
        linkPostTag("blog-platform-architecture-overview", "api-design", now);
    }

    private void initializeComments() {
        User author = userRepository.findByUsername("author").orElseThrow();
        User user = userRepository.findByUsername("user").orElseThrow();
        Instant now = Instant.now();

        Post springPost = findPostBySlug("getting-started-spring-boot-3");
        Post reactPost = findPostBySlug("react-19-features");
        Post travelPost = findPostBySlug("10-days-da-nang-travel-guide");

        Comment comment1 = commentRepository.save(Comment.builder()
                .content("Great article! Very helpful for beginners.")
                .createdAt(now.minusSeconds(86400))
                .updatedAt(now.minusSeconds(86400))
                .post(springPost)
                .user(user)
                .build());

        commentRepository.save(Comment.builder()
                .content("Thanks! Glad it helped.")
                .createdAt(now.minusSeconds(82800))
                .updatedAt(now.minusSeconds(82800))
                .post(springPost)
                .user(author)
                .parentComment(comment1)
                .build());

        commentRepository.save(Comment.builder()
                .content("Could you cover Spring Security in a follow-up?")
                .createdAt(now.minusSeconds(79200))
                .updatedAt(now.minusSeconds(79200))
                .post(springPost)
                .user(user)
                .build());

        commentRepository.save(Comment.builder()
                .content("React 19 hooks look amazing!")
                .createdAt(now.minusSeconds(75600))
                .updatedAt(now.minusSeconds(75600))
                .post(reactPost)
                .user(user)
                .build());

        Comment travelComment = commentRepository.save(Comment.builder()
                .content("I visited Da Nang last month — spot on!")
                .createdAt(now.minusSeconds(72000))
                .updatedAt(now.minusSeconds(72000))
                .post(travelPost)
                .user(user)
                .build());

        commentRepository.save(Comment.builder()
                .content("So glad you enjoyed it! My Son sanctuary is a must.")
                .createdAt(now.minusSeconds(68400))
                .updatedAt(now.minusSeconds(68400))
                .post(travelPost)
                .user(author)
                .parentComment(travelComment)
                .build());

        commentRepository.save(Comment.builder()
                .content("Architecture overview is exactly what I needed.")
                .createdAt(now.minusSeconds(64800))
                .updatedAt(now.minusSeconds(64800))
                .post(findPostBySlug("blog-platform-architecture-overview"))
                .user(user)
                .build());
    }

    private void initializeLikes() {
        User user = userRepository.findByUsername("user").orElseThrow();
        User author = userRepository.findByUsername("author").orElseThrow();
        Instant now = Instant.now();

        likeRepository.saveAll(List.of(
                buildLike(author, findPostBySlug("getting-started-spring-boot-3"), now),
                buildLike(user, findPostBySlug("react-19-features"), now),
                buildLike(author, findPostBySlug("10-days-da-nang-travel-guide"), now),
                buildLike(user, findPostBySlug("blog-platform-architecture-overview"), now)
        ));
    }

    private void initializeBookmarks() {
        User user = userRepository.findByUsername("user").orElseThrow();
        Instant now = Instant.now();

        bookmarkRepository.saveAll(List.of(
                buildBookmark(user, findPostBySlug("getting-started-spring-boot-3"), now),
                buildBookmark(user, findPostBySlug("rest-apis-jwt-authentication"), Instant.now()),
                buildBookmark(user, findPostBySlug("react-19-features"), now.minusSeconds(2)),
                buildBookmark(user, findPostBySlug("docker-compose-local-development"), now.minusSeconds(3))
        ));
    }

    private void initializeNotifications() {
        User admin = userRepository.findByUsername("admin").orElseThrow();
        User author = userRepository.findByUsername("author").orElseThrow();
        User user = userRepository.findByUsername("user").orElseThrow();
        Instant now = Instant.now();

        notificationRepository.saveAll(List.of(
                Notification.builder()
                        .recipient(author)
                        .actor(user)
                        .type(Type.COMMENT)
                        .message("user commented on your post Getting Started with Spring Boot 3")
                        .redirectUrl("/posts/getting-started-spring-boot-3")
                        .isRead(false)
                        .createdAt(Instant.now())
                        .build(),
                Notification.builder()
                        .recipient(author)
                        .actor(user)
                        .type(Type.LIKE)
                        .message("user liked your post React 19 Features Every Developer Should Know")
                        .redirectUrl("/posts/react-19-features")
                        .isRead(false)
                        .createdAt(now.minusSeconds(5))
                        .build(),
                Notification.builder()
                        .recipient(author)
                        .actor(user)
                        .type(Type.COMMENT)
                        .message("user commented on your post 10 Days in Da Nang")
                        .redirectUrl("/posts/10-days-da-nang-travel-guide")
                        .isRead(true)
                        .createdAt(Instant.now())
                        .build(),
                Notification.builder()
                        .recipient(user)
                        .type(Type.SYSTEM)
                        .actor(admin)
                        .message("Welcome to BlogPlatform! Start exploring posts and bookmark your favorites.")
                        .redirectUrl("/")
                        .isRead(true)
                        .createdAt(now.minusSeconds(5))
                        .build(),
                Notification.builder()
                        .recipient(author)
                        .type(Type.ROLE_ASSIGNED)
                        .actor(admin)
                        .message("Your AUTHOR role has been confirmed by admin.")
                        .redirectUrl("/author/posts")
                        .isRead(true)
                        .createdAt(now.minusSeconds(60))
                        .build(),
                Notification.builder()
                        .recipient(author)
                        .actor(user)
                        .type(Type.LIKE)
                        .message("user liked your post Building a Blog Platform: Architecture Overview")
                        .redirectUrl("/posts/blog-platform-architecture-overview")
                        .isRead(false)
                        .createdAt(now.minusSeconds(8))
                        .build()
        ));
    }

    private Post buildPost(
            String title,
            String slug,
            String content,
            Category category,
            User author,
            Image thumbnail,
            Status status,
            int viewCount,
            int likeCount,
            Instant publishedAt,
            Instant timestamp) {
        return Post.builder()
                .title(title)
                .slug(slug)
                .content(content)
                .excerpt(content.substring(0, Math.min(150, content.length())) + "...")
                .category(category)
                .user(author)
                .image(thumbnail)
                .status(status)
                .viewCount(viewCount)
                .likeCount(likeCount)
                .publishedAt(publishedAt)
//                .createdAt(timestamp)
//                .updatedAt(timestamp)
                .build();
    }

    private String sampleContent(String topic) {
        return topic + ". This is a comprehensive article covering key concepts, practical examples, "
                + "and best practices. In this guide, we explore fundamentals and advanced techniques "
                + "that every developer should understand, with real-world scenarios and proven solutions.";
    }

    private Category findCategoryBySlug(String slug) {
        return categoryRepository.findAll().stream()
                .filter(c -> slug.equals(c.getSlug()))
                .findFirst()
                .orElseThrow();
    }

    private Tags findTagBySlug(String slug) {
        return tagsRepository.findAll().stream()
                .filter(t -> slug.equals(t.getSlug()))
                .findFirst()
                .orElseThrow();
    }

    private Post findPostBySlug(String slug) {
        return postRepository.findAll().stream()
                .filter(p -> slug.equals(p.getSlug()))
                .findFirst()
                .orElseThrow();
    }

    private void linkPostTag(String postSlug, String tagSlug, Instant createdAt) {
        Post post = findPostBySlug(postSlug);
        Tags tag = findTagBySlug(tagSlug);
        postTagsRepository.save(PostTags.builder()
                .id(PostTagsId.builder().postId(post.getId()).tagId(tag.getId()).build())
                .post(post)
                .tags(tag)
                .createdAt(createdAt)
                .build());
    }

    private Like buildLike(User user, Post post, Instant createdAt) {
        return Like.builder()
                .user(user)
                .post(post)
                .createdAt(createdAt)
                .build();
    }

    private Bookmark buildBookmark(User user, Post post, Instant createdAt) {
        return Bookmark.builder()
                .user(user)
                .post(post)
                .createdAt(createdAt)
                .build();
    }
}
