plugins {
    kotlin("jvm")
}

dependencies {
    implementation(project(":core"))
    implementation(project(":dhatupatha"))
    implementation(project(":unadipatha"))
    implementation(project(":phitsutra"))
    implementation(project(":ashtadhyayi"))
    implementation(project(":actions"))
    implementation(project(":analysis"))
    implementation(project(":linganushasanam"))
    implementation(project(":ganapatha"))
    testImplementation(kotlin("test"))
    // The SandhiKosh runner takes its ordinals (चतुर्थ, अष्टम) from the numeral deriver.
    testImplementation(project(":sankhya"))
}

// Lists derived once are kept here, under a fingerprint of the engine (DerivedListCache).
val derivedLists = layout.buildDirectory.dir("derived-lists").get().asFile.path

/**
 * Derives the lists before the tests, where an engine change has made them old. A step of its own may use most of the processor and Java's optimising
 * compiler, which pays off in a run this long; a test process may use neither. With lists that are still right it only compares the fingerprint.
 */
val deriveLists = tasks.register<JavaExec>("deriveLists") {
    group = "verification"
    description = "Derives the lists of kṛt stems and participles the tests read, if the engine has changed."
    dependsOn(tasks.named("testClasses"))
    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("dev.panini.derivation.DeriveLists")
    maxHeapSize = "2g"
    workingDir = rootDir
    systemProperty("panini.cacheDir", derivedLists)
    systemProperty("java.util.concurrent.ForkJoinPool.common.parallelism", (Runtime.getRuntime().availableProcessors() * 2 / 3).coerceAtLeast(1).toString())
}

tasks.withType<Test> {
    dependsOn(deriveLists)
    useJUnitPlatform()
    systemProperty("panini.cacheDir", derivedLists)
    workingDir = rootDir
    // Several corpus/provenance fixtures retain complete derivation traces.
    // Concurrent classes and methods multiply the same source-backed indexes
    // and can exhaust the fixed test-worker heap.
    systemProperty("junit.jupiter.execution.parallel.enabled", "false")
    // Separate processes have a heap each, so the classes are shared out among a few of them instead.
    maxParallelForks = (Runtime.getRuntime().availableProcessors() / 4).coerceIn(1, 3)
}

tasks.register<JavaExec>("sandhiKoshEvaluation") {
    group = "verification"
    description = "Runs the explicitly configured external SandhiKosh corpus benchmark."
    dependsOn(tasks.named("testClasses"))
    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("dev.panini.derivation.SandhiKoshEvaluationRunner")
    // The declared lexicon derives every paradigm of ~6,900 names; the default heap (a quarter of RAM) is not enough.
    maxHeapSize = providers.gradleProperty("sandhikoshHeap").getOrElse("16g")
    workingDir = rootDir
    systemProperty("panini.cacheDir", derivedLists)
}
