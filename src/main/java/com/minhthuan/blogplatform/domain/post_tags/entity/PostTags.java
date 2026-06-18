package com.minhthuan.blogplatform.domain.post_tags.entity;

import com.minhthuan.blogplatform.domain.post.entity.Post;
import com.minhthuan.blogplatform.domain.post_tags.key.PostTagsId;
import com.minhthuan.blogplatform.domain.tags.entity.Tags;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "post_tags")
@Entity
public class PostTags {
    @EmbeddedId
    private PostTagsId id;

    @MapsId("postId")
    @ManyToOne
    @JoinColumn(name = "post_id")
    private Post post;

    @MapsId("tagId")
    @ManyToOne
    @JoinColumn(name = "tag_id")
    private Tags tags;

    private LocalDateTime createdAt;
}
