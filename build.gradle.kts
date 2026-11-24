plugins {
    java
    id("org.springframework.boot") version "3.3.4"
    id("io.spring.dependency-management") version "1.1.6"
    id("org.liquibase.gradle") version "2.2.2" apply false
    id("com.github.node-gradle.node") version "7.1.0" apply false
}

group = "ru.library"
version = "0.0.1-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

val springProfiles = mutableListOf<String>()
if (project.hasProperty("front")) springProfiles.add("front")
if (project.hasProperty("prod")) springProfiles.add("prod") else springProfiles.add("dev")
val currentProfiles = springProfiles.joinToString(",")
logger.quiet("Current profiles are: $currentProfiles")

if (springProfiles.contains("front")) {
    apply(from = "build.front.gradle")
}
if (springProfiles.contains("dev")) {
    apply(from = "build.migrations.gradle")
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.6.0")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation("org.liquibase:liquibase-core:4.29.2")

    if (springProfiles.contains("prod")) {
        runtimeOnly("org.postgresql:postgresql:42.7.4")
    } else {
        runtimeOnly("com.h2database:h2:2.2.224")
        runtimeOnly("org.postgresql:postgresql:42.7.4")
    }

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
    useJUnitPlatform()
    systemProperty("spring.profiles.active", currentProfiles)
}

tasks.named<org.springframework.boot.gradle.tasks.run.BootRun>("bootRun") {
    args("--spring.profiles.active=$currentProfiles")
}

tasks.processResources {
    filesMatching("**/application.yml") {
        filter { line -> line.replace("active: dev", "active: $currentProfiles") }
    }
}