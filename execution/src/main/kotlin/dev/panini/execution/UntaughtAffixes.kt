package dev.panini.execution

import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.grammaticalInvocations

/** राम + यञ्: a stem or root with an affix that no sūtra gives it. The name still works in the program, but it cannot be said, so it is a warning. */
internal object UntaughtAffixes {
    const val CODE = "AFFIX_NOT_TAUGHT"

    /** The nouns of every sentence, in the procedures too. */
    fun nouns(statements: List<PvmScriptStatement>): List<SubantaPada> {
        val sentences = statements.filterIsInstance<PvmScriptStatement.Sentence>() +
            statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>().flatMap { it.body }
        return sentences.flatMap { it.program?.grammaticalInvocations().orEmpty() }.flatMap { (it.vakya as? AkhyataVakya)?.padas.orEmpty() }.filterIsInstance<SubantaPada>()
    }

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        return nouns(statements).filter { StatedAffixReading.words(it.pratipadika)?.isEmpty() == true }.mapNotNull { pada ->
                val span = pada.sourceSpan ?: return@mapNotNull null
                PrakriyaDiagnostic(span.start, span.endExclusive - span.start,
                    "नास्ति सूत्रम्। (No sūtra gives this affix to ${pada.pratipadika.sourceText.substringBeforeLast('+').trim()}, so the word cannot be formed.)",
                    PrakriyaDiagnosticSeverity.WARNING, code = CODE, offendingText = source.substring(span.start, span.endExclusive))
            }.distinctBy { it.offset }
    }
}
