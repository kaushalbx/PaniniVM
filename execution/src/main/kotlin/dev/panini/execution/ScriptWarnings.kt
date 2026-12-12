package dev.panini.execution

import java.io.File

/** A program's coded warnings, one line each with its place. Style hints stay in the editor. */
object ScriptWarnings {
    fun of(file: File): List<String> {
        val source = runCatching { file.readText() }.getOrElse { return emptyList() }
        return runCatching { PrakriyaScriptValidator.validate(source) }.getOrDefault(emptyList())
            .filter { it.severity == PrakriyaDiagnosticSeverity.WARNING && it.code != "VALIDATION" }
            .map { warning ->
                val before = source.take(warning.offset)
                val column = warning.offset - (before.lastIndexOf('\n') + 1) + 1
                "${file.name}:${before.count { it == '\n' } + 1}:$column: warning ${warning.code}: ${warning.message}"
            }
    }
}
