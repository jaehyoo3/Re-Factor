package com.refactor.refactorserver.domain.analysis.entity;

import com.refactor.refactorserver.domain.article.entity.Article;
import com.refactor.refactorserver.global.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "article_analysis")
public class ArticleAnalysis extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article; // 어떤 글에 대한 분석인지

    @Enumerated(EnumType.STRING)
    private TargetLevel targetLevel; // JUNIOR, SENIOR (확장성 고려)

    @Column(columnDefinition = "TEXT")
    private String easySummary; // 3줄 요약 (ELI5)

    @Column(length = 500)
    private String interviewQuestion; // 생성된 면접 질문

    @Column(columnDefinition = "TEXT")
    private String modelAnswer; // 모범 답안

    @Builder
    public ArticleAnalysis(Article article, TargetLevel targetLevel, String easySummary, String interviewQuestion, String modelAnswer) {
        this.article = article;
        this.targetLevel = targetLevel;
        this.easySummary = easySummary;
        this.interviewQuestion = interviewQuestion;
        this.modelAnswer = modelAnswer;
    }
}