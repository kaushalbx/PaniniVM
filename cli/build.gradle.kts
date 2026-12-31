plugins {
    kotlin("jvm")
    application
}

dependencies {
    implementation(project(":ashtadhyayi"))
    implementation(project(":core"))
    implementation(project(":execution"))
    implementation(project(":parser"))
    implementation(project(":sankhya"))
    implementation(project(":actions"))
    implementation(project(":dhatupatha"))
    implementation(project(":compiler"))
    implementation(project(":derivation"))
    implementation(project(":unadipatha"))
    implementation(project(":phitsutra"))
    implementation(project(":analysis"))
    implementation(project(":aryabhatiya"))
    implementation(project(":katapayadi"))
    implementation(project(":bhutasamkhya"))
    implementation("org.eclipse.lsp4j:org.eclipse.lsp4j:0.23.1")
    testImplementation(kotlin("test"))
}

application {
    mainClass.set("dev.panini.MainKt")
    // The ahead-of-time cache (JEP 483, 514, 515) holds the classes a run loads and links, and the methods it profiles, so a
    // run starts with them. installDist trains it once; a run without it simply starts slower.
    applicationDefaultJvmArgs = listOf("-XX:+IgnoreUnrecognizedVMOptions", "-XX:AOTCache=__APP_HOME__/lib/pvm.aot",
        "-Xlog:aot=off", "-Xlog:cds=off", "-Xlog:cds*=off",
        // To read Devanagari arguments on Windows (WindowsArguments).
        "--enable-native-access=ALL-UNNAMED")
}

tasks.named<CreateStartScripts>("startScripts") {
    doLast {
        unixScript.writeText(unixScript.readText().replace("__APP_HOME__", "'\"\$APP_HOME\"'"))
        windowsScript.writeText(windowsScript.readText().replace("__APP_HOME__", "%APP_HOME%"))
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
    workingDir = rootDir
    systemProperty("panini.cli.test.classpath", sourceSets.main.get().runtimeClasspath.asPath)
}

tasks.withType<JavaExec> {
    workingDir = rootDir
    standardInput = System.`in`
}

tasks.register<JavaExec>("renderExamples") {
    group = "documentation"
    description = "Regenerates readable Sanskrit .txt companions for all example .pvm files."
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set(application.mainClass)
    args("--render-readable", rootProject.file("examples").absolutePath)
}

// Trains the ahead-of-time cache on one broad program. The classpath is the start script's own, in its order, since the
// JVM uses a cache only with the classpath it was made with.
val aotCache = tasks.register<JavaExec>("aotCache") {
    group = "distribution"
    description = "Trains the launcher's ahead-of-time cache."
    val lib = layout.buildDirectory.dir("install/cli/lib")
    val scriptClasspath = tasks.named<CreateStartScripts>("startScripts").map { it.classpath!!.files.map { file -> file.name } }
    classpath = files(lib.zip(scriptClasspath) { dir, names -> names.map { dir.file(it).asFile } })
    mainClass.set(application.mainClass)
    workingDir = rootDir
    args("--eval", rootProject.file("examples/algorithms/heap_sort.pvm").absolutePath)
    jvmArgumentProviders += CommandLineArgumentProvider { listOf("-XX:AOTCacheOutput=${lib.get().file("pvm.aot").asFile.absolutePath}") }
    standardOutput = org.apache.commons.io.output.NullOutputStream.INSTANCE
}
tasks.named("installDist") { finalizedBy(aotCache) }
