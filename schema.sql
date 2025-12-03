-- 1. 초기화 (기존 테이블이 있다면 삭제)
DROP TABLE IF EXISTS article_analysis;
DROP TABLE IF EXISTS article;
DROP TABLE IF EXISTS member;
DROP TABLE IF EXISTS provider;

-- 2. Provider (뉴스 제공자/블로그)
CREATE TABLE provider (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'PK',
                          name VARCHAR(100) NOT NULL COMMENT '블로그 이름 (예: 우아한형제들)',
                          rss_url VARCHAR(255) NOT NULL UNIQUE COMMENT 'RSS 주소 (중복 불가)',
                          icon_url VARCHAR(255) COMMENT '블로그 아이콘/로고 URL',
                          created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '생성일',
                          updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '수정일'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='뉴스 소스 관리';

-- 3. Article (수집된 원본 뉴스)
CREATE TABLE article (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'PK',
                         provider_id BIGINT NOT NULL COMMENT 'Provider FK',
                         title VARCHAR(255) NOT NULL COMMENT '글 제목',
                         content TEXT COMMENT '글 본문 (RSS Description)',
                         original_link VARCHAR(255) NOT NULL UNIQUE COMMENT '원본 링크 (중복 수집 방지)',
                         published_at DATETIME COMMENT '원본 글 발행일',
                         view_count BIGINT DEFAULT 0 COMMENT '조회수',
                         created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                         updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

                         FOREIGN KEY (provider_id) REFERENCES provider(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='수집된 뉴스 기사';

-- 4. ArticleAnalysis (AI 분석 결과 - 핵심)
CREATE TABLE article_analysis (
                                  id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'PK',
                                  article_id BIGINT NOT NULL COMMENT 'Article FK',
                                  target_level VARCHAR(20) NOT NULL DEFAULT 'JUNIOR' COMMENT '타겟 독자 (JUNIOR/SENIOR)',

                                  easy_summary TEXT COMMENT 'AI가 요약한 쉬운 설명 (ELI5)',
                                  interview_question VARCHAR(500) COMMENT '생성된 면접 질문',
                                  model_answer TEXT COMMENT '모범 답안',

                                  created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                                  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

                                  FOREIGN KEY (article_id) REFERENCES article(id) ON DELETE CASCADE,
                                  UNIQUE KEY uk_article_level (article_id, target_level) COMMENT '하나의 글에는 레벨별로 하나의 분석만 존재'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='AI 분석 데이터';

-- 5. Member (구독자)
CREATE TABLE member (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT 'PK',
                        email VARCHAR(100) NOT NULL UNIQUE COMMENT '이메일',
                        name VARCHAR(50) NOT NULL COMMENT '사용자 이름',
                        is_subscribed TINYINT(1) DEFAULT 1 COMMENT '구독 여부 (1: true, 0: false)',
                        created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
                        updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='구독자 정보';