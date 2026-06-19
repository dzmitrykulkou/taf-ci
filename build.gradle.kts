plugins {
    id("java")
    id("io.qameta.allure") version "4.1.0"
    id("com.diffplug.spotless") version "8.7.0"
}

group = "tafs.com"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val allureVersion = "2.35.1"
val lombokVersion = "1.18.46"

dependencies {
    implementation("com.codeborne:selenide:7.16.2")
    implementation("org.aeonbits.owner:owner:1.0.12")
    implementation("org.slf4j:slf4j-api:2.0.18")
    implementation("ch.qos.logback:logback-classic:1.5.34")
    implementation(platform("io.qameta.allure:allure-bom:$allureVersion"))
    implementation("io.qameta.allure:allure-selenide")
    compileOnly("org.projectlombok:lombok:$lombokVersion")
    annotationProcessor("org.projectlombok:lombok:$lombokVersion")

    testCompileOnly("org.projectlombok:lombok:$lombokVersion")
    testAnnotationProcessor("org.projectlombok:lombok:$lombokVersion")
    testImplementation("io.qameta.allure:allure-jupiter")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

allure {
    version.set(allureVersion)
}

spotless {
    java {
        palantirJavaFormat()
        importOrder("")
        trimTrailingWhitespace()
        removeUnusedImports()
        endWithNewline()
        formatAnnotations()
    }
}

tasks.test {
    useJUnitPlatform()
    dependsOn(tasks.named("spotlessApply"))
}