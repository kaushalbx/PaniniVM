plugins {
    kotlin("jvm") version "2.4.10"
}

group = "dev.panini"
version = "0.3.0"

kotlin {
    jvmToolchain(25)
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
    }
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.ow2.asm:asm:9.11.1")
    implementation("com.strumenta:antlr-kotlin-runtime:1.0.0-RC4")
    implementation(project(":core"))
    implementation(project(":parser"))
    implementation(project(":ganapatha"))
    compileOnly(gradleApi())
    testImplementation(gradleApi())
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
    maxParallelForks = (Runtime.getRuntime().availableProcessors() / 2).coerceAtLeast(1)
    forkEvery = 0          // reuse JVM across test classes (faster startup)
    maxHeapSize = "512m"
}

subprojects {
    plugins.withId("org.jetbrains.kotlin.jvm") {
        if (name != "idea-plugin") {
            dependencies {
                add("implementation", kotlin("stdlib"))
            }
        }
        kotlin {
            jvmToolchain(25)
        }
        tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
            compilerOptions {
                jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
            }
        }
        tasks.withType<JavaCompile>().configureEach {
            targetCompatibility = "21"
            sourceCompatibility = "21"
        }
    }
    tasks.withType<Test> {
        maxHeapSize = "1536m"
        // Java's optimising compiler took three quarters of the processor time of a test run and saved none of it: a test
        // process ends before the optimised code pays off. The quick compiler alone leaves the cores to the tests.
        jvmArgs("-XX:TieredStopAtLevel=1", "-XX:+UseParallelGC", "-XX:ParallelGCThreads=2")
        // Word lists are derived on every core; one test process must not take them all from the others.
        systemProperty("java.util.concurrent.ForkJoinPool.common.parallelism", "3")
        systemProperties(
            "junit.jupiter.execution.parallel.enabled" to "true",
            "junit.jupiter.execution.parallel.mode.default" to "concurrent",
            "junit.jupiter.execution.parallel.mode.classes.default" to "concurrent",
            "junit.jupiter.execution.parallel.config.strategy" to "fixed",
            "junit.jupiter.execution.parallel.config.fixed.parallelism" to "2",
            // Without this the pool adds threads whenever one waits, and many slow tests then share the processor.
            "junit.jupiter.execution.parallel.config.fixed.max-pool-size" to "2",
            // A test that loops forever fails after five minutes instead of stalling the build;
            // a separate thread lets the timeout fire even when the loop never checks for interruption.
            "junit.jupiter.execution.timeout.default" to "5 m",
            "junit.jupiter.execution.timeout.thread.mode.default" to "SEPARATE_THREAD"
        )
    }
}

tasks.register("renderExamples") {
    group = "documentation"
    description = "Regenerates readable Sanskrit .txt companions for all example .pvm files."
    dependsOn(":cli:renderExamples")
}
