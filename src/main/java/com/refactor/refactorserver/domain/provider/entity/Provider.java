package com.refactor.refactorserver.domain.provider.entity;

import com.refactor.refactorserver.global.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;

// domain/provider/entity/Provider.java
@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "provider")
public class Provider extends BaseTimeEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name; // 예: 우아한형제들 기술블로그

    @Column(nullable = false, unique = true)
    private String rssUrl; // 예: https://techblog.woowahan.com/feed/

    private String iconUrl; // 블로그 로고 이미지 (UI용)

    @Builder
    public Provider(String name, String rssUrl, String iconUrl) {
        this.name = name;
        this.rssUrl = rssUrl;
        this.iconUrl = iconUrl;
    }
}