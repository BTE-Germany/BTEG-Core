plugins {
    java
    alias(libs.plugins.lombok)
    id("buildlogic.java-conventions")
    `maven-publish`
}

version = "1.0-SNAPSHOT"

dependencies {
    api(libs.org.spongepowered.configurate.core)
    api(libs.org.spongepowered.configurate.hocon)
    api(libs.org.spongepowered.configurate.yaml)
    api(libs.co.aikar.acf.core)
    compileOnly(libs.net.kyori.adventure.text.minimessage)
    compileOnly(libs.net.kyori.adventure.text.serializer.legacy)
    compileOnly(libs.org.json.json)
    implementation(libs.caffeine)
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