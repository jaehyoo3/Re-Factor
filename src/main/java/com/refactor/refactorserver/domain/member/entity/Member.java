package com.refactor.refactorserver.domain.member.entity;

import com.refactor.refactorserver.global.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "member")
public class Member extends BaseTimeEntity {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String name;

    private boolean isSubscribed; // 구독 활성화 여부

    @Builder
    public Member(String email, String name) {
        this.email = email;
        this.name = name;
        this.isSubscribed = true;
    }
}