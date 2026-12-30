plugins {
  java
}

group = "com.example"
version = "0.1.0"

repositories {
  mavenCentral()
  maven(url = "https://repo.papermc.io/repository/maven-public/") {
    name = "papermc"
  }
}

dependencies {
  compileOnly("io.papermc.paper:paper-api:26.3.build.+")
}

java {
  toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

// Builds the plugin and copies it into the local test server.
tasks.register<Copy>("deployPlugin") {
  from(tasks.jar)
  into("paper/plugins")
  rename { "Pickcraft.jar" }
}
