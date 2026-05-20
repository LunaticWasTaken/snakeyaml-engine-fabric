plugins {
  id("java")
}

version = "3.0.1"

repositories {
  mavenCentral()
}

dependencies {}

tasks.processResources {
  inputs.property("version", version)

  filesMatching("fabric.mod.json") {
    expand("version" to version)
  }
}

tasks.jar {
  from("LICENSE")
}

tasks.withType<JavaCompile>().configureEach {
  options.release = 11
}

java {
  sourceCompatibility = JavaVersion.VERSION_11
  targetCompatibility = JavaVersion.VERSION_11
}
