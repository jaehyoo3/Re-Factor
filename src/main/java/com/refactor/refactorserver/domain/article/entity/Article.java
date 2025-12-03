package com.refactor.refactorserver.domain.article.entity;

import com.refactor.refactorserver.domain.provider.entity.Provider;
import com.refactor.refactorserver.global.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "article", indexes = @Index(name = "idx_article_link", columnList = "originalLink", unique = true))
public class Article extends BaseTimeEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id")
    private Provider provider; // 어디서 가져왔는지

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String content; // RSS의 description (AI에게 보낼 재료)

    @Column(nullable = false)
    private String originalLink; // 클릭 시 이동할 원본 주소

    private LocalDateTime publishedAt; // 실제 글 발행일

    private Long viewCount; // 조회수 (인기글 선정용)

    @Builder
    public Article(Provider provider, String title, String content, String originalLink, LocalDateTime publishedAt) {
        this.provider = provider;
        this.title = title;
        this.content = content;
        this.originalLink = originalLink;
        this.publishedAt = publishedAt;
        this.viewCount = 0L;
    }
}