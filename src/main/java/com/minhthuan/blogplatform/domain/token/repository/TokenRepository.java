package com.minhthuan.blogplatform.domain.token.repository;

import com.minhthuan.blogplatform.domain.token.entity.Token;
import com.minhthuan.blogplatform.domain.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
    Optional<Token> findByUser(User user);

    Optional<Token> findByToken(String token);

    boolean existsByToken(String token);
}
