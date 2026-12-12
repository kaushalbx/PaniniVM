package dev.panini.execution

import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.Prakriya
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SourceCorrection
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.vyakaranam.ast.grammaticalInvocations
import dev.panini.vyakaranam.ast.hasContradictorySanadiVikarana

/** A verb whose vikaraṇa cannot follow its sanādi affix (युज् + णिच् + श्नम् + …); the fix drops the vikaraṇa. */
internal object SanadiVikaranaCheck {
    const val CODE: String = "SANADI_VIKARANA"

    fun analyze(source: String, document: ProgramDocument): List<PrakriyaDiagnostic> = document.items.flatMap { item ->
        when (item) {
            is Ukti -> listOf(item.body)
            is Prakriya -> item.body
            else -> emptyList()
        }
    }.flatMap { it.grammaticalInvocations() }.flatMap { it.vakya.padas }.filterIsInstance<TingantaPada>()
        .filter { it.hasContradictorySanadiVikarana() }.mapNotNull { verb ->
            val span = verb.sourceSpan ?: return@mapNotNull null
            val vikarana = requireNotNull(verb.vikarana).upadesha
            val written = source.substring(span.start, span.endExclusive)
            val segment = Regex("""\s*\+\s*${Regex.escape(vikarana)}(?=\s*\+)""").find(written)
            val fix = segment?.let { SourceCorrection(
                DocumentSourceSpan(span.start + it.range.first, span.start + it.range.last + 1), "", "विकरणं त्यज (remove $vikarana)") }
            PrakriyaDiagnostic(span.start, span.endExclusive - span.start,
                "'$vikarana' सनाद्यन्तात् धातोः न भवति। ($vikarana cannot follow a sanādi stem, 3.1.32: before a present ending " +
                    "it takes शप्, or यक् in the passive.)",
                code = CODE, offendingText = written, corrections = listOfNotNull(fix))
        }.distinctBy { it.offset }
}
