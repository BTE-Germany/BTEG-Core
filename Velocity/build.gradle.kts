plugins {
    java
    alias(libs.plugins.lombok)
    id("buildlogic.java-conventions")
    `maven-publish`
}

version = "1.0-SNAPSHOT"

dependencies {
    api(project(":core-common"))
    api(libs.co.aikar.acf.velocity)
    compileOnly(libs.com.velocitypowered.velocity.api)
    annotationProcessor(libs.com.velocitypowered.velocity.api)
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])

            groupId = project.group.toString()
            artifactId = project.name
            version = project.version.toString()
        }
    }
}