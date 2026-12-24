plugins {
    kotlin("jvm")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":parser"))
    implementation(project(":ashtadhyayi"))
    implementation(project(":derivation"))
    implementation(project(":unadipatha"))
    implementation(project(":analysis"))
    implementation(project(":sankhya"))
    implementation(project(":katapayadi"))
    implementation(project(":aryabhatiya"))
    implementation(project(":bhutasamkhya"))
    implementation(project(":actions"))
    implementation(project(":dhatupatha"))
    implementation(project(":ganapatha"))
    implementation(project(":linganushasanam"))
    testImplementation(kotlin("test"))
    testImplementation("com.google.code.gson:gson:2.11.0")
}

tasks.withType<Test> {
    useJUnitPlatform()
    workingDir = rootDir
    maxParallelForks = (Runtime.getRuntime().availableProcessors() / 4).coerceIn(1, 2)
    inputs.files(
        rootProject.fileTree("examples") {
            include("**/*.pvm", "**/*.txt")
        },
        rootProject.fileTree("projects") { include("**/*.pvm") },
    )
}

tasks.register<JavaExec>("executionBenchmark") {
    group = "benchmark"
    description = "Benchmarks script parsing and interpreted execution."
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("dev.panini.execution.ExecutionBenchmark")
}

// The error reference and the map of section numbers to pages ship with the runtime, so messages and `cli --explain`
// read the same text the documentation shows.
tasks.named<ProcessResources>("processResources") {
    from(rootProject.files("docs/reference/error-codes.md", "docs/reference/language/sections.json")) {
        into("pvm-docs")
    }
}
