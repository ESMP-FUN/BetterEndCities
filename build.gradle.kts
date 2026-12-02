import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import proguard.gradle.ProGuardTask

buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        // 7.9.1+ reads Java 25 class files (the Paper 26.x API).
        classpath("com.guardsquare:proguard-gradle:7.10.0")
        classpath("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.20")
    }
    configurations.classpath {
        resolutionStrategy.force("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.20")
    }
}

plugins {
    kotlin("jvm") version "2.4.21"
    id("com.gradleup.shadow") version "9.6.1"
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "com.esmpfun"
version = "0.6.0"

// ============================================================================
// One jar for every supported Minecraft version (26.1 and newer):
//   ./gradlew build     build/libs/BetterEndCities-<version>.jar
//
// common holds everything that is the same everywhere and compiles against the
// oldest API, so nothing newer slips in. At startup ServerAdapters picks the
// newest adapter that fits.
// ============================================================================
val paper261 = "26.1.2.build.72-stable"
val paper263 = "26.3.build.249-stable"
// TODO(26.4): no Paper 26.4 API is published yet. Point this at it once it is.
val paper264 = (findProperty("paper264Api") as String?) ?: paper263

val paperApi = mapOf(
    ":common" to paper261,
    ":adapter-v26_3" to paper263,
    ":adapter-v26_4" to paper264,
)

allprojects {
    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/") {
            name = "papermc-repo"
        }
        maven("https://jitpack.io")
        maven("https://repo.faststats.dev/releases") {
            name = "faststatsReleases"
        }
    }

    apply(plugin = "org.jetbrains.kotlin.jvm")

    // The Paper 26 API is compiled for Java 25, and every supported server runs it.
    configure<KotlinJvmProjectExtension> {
        jvmToolchain(25)
    }
}

subprojects {
    dependencies {
        "compileOnly"("io.papermc.paper:paper-api:${paperApi.getValue(path)}")
        if (path != ":common") "compileOnly"(project(":common"))
    }
}

project(":adapter-v26_4") {
    dependencies { "compileOnly"(project(":adapter-v26_3")) }
}

project(":common") {
    dependencies {
        "implementation"("org.jetbrains.kotlin:kotlin-stdlib")
        "implementation"("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")

        // Every Paper and Spigot server ships both drivers, and the plugin class loader asks
        // the server for any class the jar lacks, so Hikari finds them there. Compiled against
        // what Paper 26.1.2, the oldest supported server, ships.
        "compileOnly"("org.xerial:sqlite-jdbc:3.49.1.0")
        "compileOnly"("com.mysql:mysql-connector-j:9.2.0")
        "implementation"("com.zaxxer:HikariCP:6.2.1")

        "implementation"("com.github.darkstarworks.PluginPulse:pluginpulse-core:v0.8.0")

        "implementation"("dev.faststats.metrics:bukkit:0.28.0")

        "testImplementation"("org.junit.jupiter:junit-jupiter:5.10.1")
        "testRuntimeOnly"("org.junit.platform:junit-platform-launcher")
        "testImplementation"("io.papermc.paper:paper-api:$paper261")
    }

    // The tests also check the shipped config.yml and messages.yml.
    extensions.getByType<SourceSetContainer>().named("test") {
        resources.srcDir(rootProject.file("src/main/resources"))
    }

    tasks.withType<Test>().configureEach { useJUnitPlatform() }
}

// ProGuard rebuilds every stack frame from the classes it is given as libraries, reading
// each class from the first jar that has it. The oldest API comes first, so a frame in the
// shared code can never name a type only newer servers have; the newer jar fills in the rest.
val proguardApiOldest: Configuration = configurations.create("proguardApiOldest")
val proguardApiNewer: Configuration = configurations.create("proguardApiNewer") { isTransitive = false }
val proguardLibraries: Configuration = configurations.create("proguardLibraries") { isTransitive = false }

dependencies {
    implementation(project(":common"))
    implementation(project(":adapter-v26_3"))
    implementation(project(":adapter-v26_4"))

    proguardApiOldest("io.papermc.paper:paper-api:$paper261")
    proguardApiNewer("io.papermc.paper:paper-api:$paper263")
    proguardLibraries("org.xerial:sqlite-jdbc:3.49.1.0")
    proguardLibraries("com.mysql:mysql-connector-j:9.2.0")
}

tasks {
    shadowJar {
        // The full jar before shrinking; only an input for proguardJar.
        archiveClassifier.set("full")
        destinationDirectory.set(layout.buildDirectory.dir("shadow"))
        from("SOURCE-AVAILABLE.txt")

        // Kotlin is not relocated; everything that can clash with other plugins is.
        relocate("com.zaxxer.hikari", "com.esmpfun.betterend.hikari")
        relocate("io.github.darkstarworks.pluginpulse", "com.esmpfun.betterend.pluginpulse")
        // Not gson: FastStats uses the copy Paper ships.
        relocate("dev.faststats", "com.esmpfun.betterend.faststats")
        mergeServiceFiles()

        // Signature files of a shaded signed jar no longer match and fail the load.
        exclude("META-INF/*.SF")
        exclude("META-INF/*.DSA")
        exclude("META-INF/*.RSA")

        exclude("module-info.class")
        exclude("META-INF/versions/*/module-info.class")
        exclude("META-INF/maven/**")
    }
    jar {
        enabled = false
    }
}

val shippedJar = layout.buildDirectory.file("libs/${rootProject.name}-$version.jar")

val proguardJar = tasks.register<ProGuardTask>("proguardJar") {
    dependsOn(tasks.shadowJar)
    injars(tasks.shadowJar.flatMap { it.archiveFile })
    outjars(shippedJar)
    configuration("proguard-rules.pro")

    // JDK 25 ships without jmods, so the Java classes are read from JDK 21's.
    val jmods = javaToolchains.launcherFor { languageVersion.set(JavaLanguageVersion.of(21)) }
        .map { it.metadata.installationPath.dir("jmods") }
    listOf("java.base", "java.logging", "java.sql", "java.naming", "java.management", "java.desktop",
        "java.net.http", "java.security.jgss", "java.security.sasl", "java.transaction.xa", "jdk.unsupported")
        .forEach { m -> libraryjars(jmods.map { it.file("$m.jmod") }) }
    libraryjars(proguardApiOldest)
    libraryjars(proguardApiNewer)
    libraryjars(proguardLibraries)
}

tasks.assemble { dependsOn(proguardJar) }
tasks.build { dependsOn(proguardJar) }

tasks.processResources {
    val props = mapOf("version" to version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("paper-plugin.yml") {
        expand(props)
    }
}

runPaper {
    disablePluginJarDetection()
}

tasks.runServer {
    dependsOn(proguardJar)
    // ./gradlew runServer -PrunMc=26.1.2 boots the same jar on another version.
    val mc = (findProperty("runMc") as String?) ?: "26.3"
    minecraftVersion(mc)
    pluginJars(shippedJar)
    // Runs in the shared test server for this version, see ../test-servers/README.md.
    runDirectory.set(file("../test-servers/paper-$mc"))
    jvmArgs("-DbundlerRepoDir=${file("../test-servers/shared").path}", "-Xms256M", "-Xmx1G")
}
