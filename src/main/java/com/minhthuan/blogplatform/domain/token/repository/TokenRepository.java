package com.minhthuan.blogplatform.domain.token.repository;

import com.minhthuan.blogplatform.domain.token.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
}
