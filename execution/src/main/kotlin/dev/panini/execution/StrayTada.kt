package dev.panini.execution

import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Invocation

/** A sentence that begins with तदा but has no यदि or यदा to belong to: तदा adds nothing to it, least of all a place in a loop. */
internal object StrayTada {
    const val CODE: String = "TADA_WITHOUT_YADI"

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> = statements.flatMap { statement ->
        when (statement) {
            is PvmScriptStatement.Sentence -> listOf(statement)
            is PvmScriptStatement.PrakriyaDefinition -> statement.body
            else -> emptyList()
        }
    }.filter { ((it.program as? Invocation)?.vakya?.padas?.firstOrNull() as? AvyayaPada)?.form == "तदा" }.map { sentence ->
        val offset = source.indexOf(sentence.text).coerceAtLeast(0)
        PrakriyaDiagnostic(offset, "तदा".length, "अस्य 'तदा' इत्यस्य 'यदि' 'यदा' वा नास्ति। (This तदा follows no यदि or यदा, " +
            "so it changes nothing. A loop's body is the one sentence of its तावत्.)",
            severity = PrakriyaDiagnosticSeverity.WARNING, code = CODE, offendingText = "तदा",
            // The fix drops तदा with the space after it, leaving the sentence as it reads anyway.
            corrections = listOf(dev.panini.vyakaranam.ast.SourceCorrection(
                dev.panini.vyakaranam.ast.DocumentSourceSpan(offset, offset + "तदा".length +
                    source.drop(offset + "तदा".length).takeWhile { it == ' ' }.length),
                "", "तदा इति अपनय (remove तदा)")))
    }
}
