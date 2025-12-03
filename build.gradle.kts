plugins {
    java
    id("org.springframework.boot") version "3.5.9-SNAPSHOT"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.refactor"
version = "0.0.1-SNAPSHOT"
description = "Re Factor"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
    maven { url = uri("https://repo.spring.io/snapshot") }
}

dependencies {
    // [Web] API 서버 구축 및 유효성 검사
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // [Data] MySQL(JPA) & Redis(캐시/대기열)
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-data-redis")
    runtimeOnly("com.mysql:mysql-connector-j")

    // [Messaging] Kafka (비동기 처리 & 데이터 파이프라인 핵심)
    implementation("org.springframework.kafka:spring-kafka")

    // [Crawling] RSS 파싱(Rome) & HTML 파싱(Jsoup)
    implementation("com.rometools:rome:2.1.0")
    implementation("org.jsoup:jsoup:1.17.2")

    // [Notification] 이메일 발송 & HTML 템플릿(Thymeleaf)
    implementation("org.springframework.boot:spring-boot-starter-mail")
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf") // *주의: 뷰가 아니라 이메일 본문 생성용

    // [Utils] 롬복 & JSON 처리
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    implementation("com.fasterxml.jackson.core:jackson-databind")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310") // Java 8 날짜 타입 처리

    // [Test]
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework.kafka:spring-kafka-test")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
