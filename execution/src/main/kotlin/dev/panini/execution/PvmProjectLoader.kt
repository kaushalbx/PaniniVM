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

    fun loadLibraryRegistry(entryFile: File): PrakriyaRegistry {
        val projectDir = entryFile.parentFile ?: entryFile.absoluteFile.parentFile
            ?: error("Cannot determine project directory for ${entryFile.path}")
        val registry = PrakriyaRegistry()
        projectSources(projectDir)
            .filter { it.canonicalPath != entryFile.canonicalPath }
            .sortedBy { it.relativeTo(projectDir).invariantSeparatorsPath }
            .forEach { library ->
                val parsed = parsedLibrary(library)
                registerDeclarations(
                    registry,
                    parsed,
                    sourceFile = library.relativeTo(projectDir).invariantSeparatorsPath,
                    includeExecutionModifiers = false,
                )
            }
        return registry
    }

    private fun parsedLibrary(library: File): List<PvmScriptStatement> {
        val path = library.canonicalPath
        val source = try { readSource(library) } catch (failure: java.io.IOException) {
            throw IllegalArgumentException("Cannot read PVM library '$path'.", failure)
        }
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
        return directory != null && runCatching { projectSources(directory).toList().any { it.canonicalPath != file.canonicalPath } }.getOrDefault(false)
    }

    /**
     * The .pvm files of a project: its folder and subfolders down to [MAX_DEPTH], hidden folders left out. A script run
     * from a folder that is no project, such as a temp or home folder, would otherwise make this walk the whole tree;
     * past [MAX_ENTRIES] entries the folder is not treated as a project.
     */
    private fun projectSources(directory: File): Sequence<File> {
        var seen = 0
        return directory.walkTopDown().maxDepth(MAX_DEPTH)
            .onEnter { it == directory || !it.name.startsWith(".") }
            .onEach { require(++seen <= MAX_ENTRIES) {
                "'${directory.path}' holds more than $MAX_ENTRIES files, so it is not read as a PVM project; move the script into its own folder." } }
            .filter { it.isFile && it.extension == "pvm" }
    }

    private companion object {
        const val MAX_DEPTH = 4
        const val MAX_ENTRIES = 5_000
    }

}
