package dev.panini.execution

import java.io.File
import java.util.concurrent.ConcurrentHashMap

/** Discovers project sources and registers their reusable grammatical declarations. */
internal class PvmProjectLoader(private val metrics: ExecutionMetrics? = null,
    private val readSource: (File) -> String = { it.readText() }) {
    private data class CachedSource(
        val source: String,
        val statements: List<PvmScriptStatement>,
    )

    private val parsedLibraries = ConcurrentHashMap<String, CachedSource>()
    fun registerDeclarations(
        registry: PrakriyaRegistry,
        statements: List<PvmScriptStatement>,
        sourceFile: String?,
        includeExecutionModifiers: Boolean = true,
    ) = registry.registerDeclarations(statements, sourceFile, includeExecutionModifiers)

    /** With [entrySource], only the files that declare something it may call, directly or through another such file. */
    fun loadLibraryRegistry(entryFile: File, entrySource: String? = null): PrakriyaRegistry {
        val projectDir = entryFile.parentFile ?: entryFile.absoluteFile.parentFile
            ?: error("Cannot determine project directory for ${entryFile.path}")
        val registry = PrakriyaRegistry()
        val libraries = projectSources(projectDir)
            .filter { it.canonicalPath != entryFile.canonicalPath }
            .sortedBy { it.relativeTo(projectDir).invariantSeparatorsPath }.toList()
        val used = if (entrySource == null) libraries else LibraryUse.called(libraries, entrySource) { HostDiagnostics.readProgram(it, readSource) }
        // A file the program imports from is loaded last, so its procedures are the ones its names call.
        val imports = entrySource?.let(Imports::all).orEmpty().map { import ->
            import to (libraries.firstOrNull { Imports.names(import.file, it.nameWithoutExtension) }
                ?: StandardLibrary.file(import.file)
                ?: throw HostException(Imports.failure(import, "No file ${import.file} is in the project.")))
        }
        val imported = imports.map { it.second }.distinct()
        fun path(file: File) = if (StandardLibrary.holds(file)) StandardLibrary.PREFIX + file.name
            else file.relativeTo(projectDir).invariantSeparatorsPath
        (used.filter { it !in imported } + imported).forEach { library ->
                val path = path(library)
                inLibrary(path) {
                    registerDeclarations(registry, parsedLibrary(library), sourceFile = path, includeExecutionModifiers = false)
                }
            }
        imports.forEach { (import, file) ->
            val path = path(file)
            val (procedures, values) = import.procedures.partition { registry.resolve(it)?.sourceFile == path }
            if (values.isNotEmpty()) registry.brought += SharedValues.bring(parsedLibrary(file), values, file.name) {
                throw HostException(Imports.failure(import, it)) }.filter { it !in registry.brought }
            procedures.forEach { registry.keepOnly(it, path) }
        }
        return registry
    }

    /** A wrong library fails the program with the library named; its error has no place in the entry file. */
    private fun inLibrary(path: String, block: () -> Unit) = try { block() } catch (error: RuntimeException) {
        val diagnostic = sourceDiagnostic(error) ?: throw error
        throw HostException(diagnostic.copy(message = "$path: ${diagnostic.message}", span = null), error)
    }

    private fun parsedLibrary(library: File): List<PvmScriptStatement> {
        val path = library.canonicalPath
        val source = HostDiagnostics.readProgram(library, readSource)
        parsedLibraries[path]?.takeIf { it.source == source }?.let {
            metrics?.recordProjectCacheHit()
            return it.statements
        }
        val parsed = PvmScript.parse(source)
        parsedLibraries[path] = CachedSource(source, parsed)
        metrics?.recordProjectCacheMiss()
        metrics?.recordParsedFile()
        metrics?.recordParsedSentences(parsed.sumOf { statement ->
            when (statement) {
                is PvmScriptStatement.Sentence -> 1
                is PvmScriptStatement.PrakriyaDefinition -> statement.body.size
                is PvmScriptStatement.AdhikaraDefinition, is PvmScriptStatement.RangeDefinition -> 0
            }
        })
        return parsed
    }

    fun hasSiblingSource(file: File): Boolean {
        val directory = file.parentFile ?: file.absoluteFile.parentFile
        // A folder too large to be a project runs the script on its own.
        if (StandardLibrary.names.isNotEmpty() && runCatching { Imports.all(readSource(file)).isNotEmpty() }.getOrDefault(false)) return true
        return directory != null && runCatching { projectSources(directory).toList().any { it.canonicalPath != file.canonicalPath } }.getOrDefault(false)
    }

    /**
     * The .pvm files of a project: its folder and subfolders down to [MAX_DEPTH], hidden folders left out. A script run
     * from a folder that is no project, such as a temp or home folder, would otherwise make this walk the whole tree;
     * past [maxEntries] entries the folder is not treated as a project.
     */
    private fun projectSources(directory: File): Sequence<File> {
        var seen = 0
        return directory.walkTopDown().maxDepth(MAX_DEPTH)
            .onEnter { it == directory || !it.name.startsWith(".") }
            .onEach { if (++seen > maxEntries) throw HostException(HostDiagnostics.projectTooLarge(directory, maxEntries)) }
            .filter { it.isFile && it.extension == "pvm" }
    }

    internal companion object {
        private const val MAX_DEPTH = 4
        const val MAX_ENTRIES = 5_000

        /** The entry bound; tests lower it so a "too large" folder needs only a few files. */
        @Volatile internal var maxEntries: Int = MAX_ENTRIES
    }

}

/** The diagnostic of source that does not parse or declare rightly, or null for any other error. */
internal fun sourceDiagnostic(error: RuntimeException, source: String = ""): ExecutionDiagnostic? = when (error) {
    is PvmSemanticException -> error.diagnostic
    is dev.panini.vyakaranam.parser.PaniniSemanticException -> ExecutionDiagnostic.from(error.diagnostic)
    is dev.panini.vyakaranam.parser.PaniniParseException -> {
        val span = error.errors.firstOrNull()?.span
        ExecutionDiagnostic(SYNTAX_ERROR, error.message ?: "Invalid Sanskrit syntax.", span,
            span?.takeIf { it.endExclusive <= source.length }?.let { source.substring(it.start, it.endExclusive) }.orEmpty())
    }
    else -> null
}
