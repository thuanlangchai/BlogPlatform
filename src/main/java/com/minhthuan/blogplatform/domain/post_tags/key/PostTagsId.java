package com.minhthuan.blogplatform.domain.post_tags.key;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PostTagsId implements Serializable {
    private Long postId;
    private Long tagId;
}
