plugins {
    id("java")
}

group = "com.github.checketts"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // ArchUnit for architecture tests (JUnit 5 integration)
    testImplementation("com.tngtech.archunit:archunit-junit5:1.0.1")
}

tasks.test {
    useJUnitPlatform()
}