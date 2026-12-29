package dev.panini.execution

import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.grammaticalInvocations

/**
 * Older case frames still accepted (§16.1), read from the parsed cases and verb, not from spelling. Each is a warning; where the newer form
 * differs only in one ending, that ending is the fix.
 * - The last member with the collection in the accusative: `सूची + अम् अन्तिम + अम् उद् + हृ` → the collection in the genitive (§7.11).
 * - A slice with भज्, an instrumental start and a dative end → genitive whole, ablative start, `पर्यन्तम्` end (§7.9); no automatic fix.
 * - The first value of a fold in the dative: `शून्य + ङे` → `शून्य + ङसिँ आङ् + रभँ + ल्यप्` (§7.6).
 * - A procedure argument labelled in the genitive (षष्ठी) before its value → the label in the locative (§11.3).
 */
internal object OlderFrames {
    const val LAST_MEMBER = "OLDER_LAST_MEMBER"
    const val SLICE = "OLDER_SLICE"
    const val FOLD_START = "OLDER_FOLD_START"
    const val ARGUMENT_LABEL = "OLDER_ARGUMENT_LABEL"

    private fun SubantaPada.only(case: Vibhakti) = sup.affixCandidates.isNotEmpty() && sup.affixCandidates.all { it.vibhakti == case }
    private fun SubantaPada.stem() = (pratipadika as? MulaPratipadika)?.text

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        val sentences = statements.filterIsInstance<PvmScriptStatement.Sentence>() +
            statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>().flatMap { it.body }
        val parameters = statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>().flatMap { definition ->
            runCatching { PrakriyaSignatureCompiler.compile(definition.body, definition.prakriya.declaredResult, definition.prakriya.resultPredicate) }
                .getOrNull()?.parameters.orEmpty().map { it.nameStem }
        }.toSet()
        return sentences.flatMap { it.program?.grammaticalInvocations().orEmpty() }.flatMap { invocation ->
            lastMember(source, invocation) + slice(source, invocation) + foldStart(source, invocation) + argumentLabels(source, invocation, parameters)
        }
    }

    private fun written(source: String, pada: SubantaPada) = pada.sourceSpan?.let { it to source.substring(it.start, it.endExclusive) }

    private fun lastMember(source: String, invocation: Invocation): List<PrakriyaDiagnostic> {
        val vakya = invocation.vakya as? AkhyataVakya ?: return emptyList()
        val verb = vakya.tinganta
        if (verb.dhatu.mulaDhatu !in setOf("हृ", "हृञ्") || verb.upasargas != listOf("उद्")) return emptyList()
        val subantas = vakya.padas.filterIsInstance<SubantaPada>()
        if (subantas.none { it.stem() == "अन्तिम" && it.only(Vibhakti.DVITIYA) }) return emptyList()
        val collection = subantas.firstOrNull { it.stem() != "अन्तिम" && it.only(Vibhakti.DVITIYA) } ?: return emptyList()
        val (span, text) = written(source, collection) ?: return emptyList()
        val fix = text.replace(Regex("""\+\s*अम्$"""), "+ ङस्").takeIf { it != text }
        return listOf(PrakriyaDiagnostic(span.start, span.endExclusive - span.start,
            "The last member is read from the collection in the genitive (§7.11): ${fix ?: "write the collection with ङस्"}.",
            PrakriyaDiagnosticSeverity.WARNING, replacement = fix, code = LAST_MEMBER, offendingText = text))
    }

    private fun slice(source: String, invocation: Invocation): List<PrakriyaDiagnostic> {
        val vakya = invocation.vakya as? AkhyataVakya ?: return emptyList()
        val verb = vakya.tinganta
        if (verb.dhatu.mulaDhatu !in setOf("भज्", "भजँ") || verb.upasargas.isNotEmpty() || verb.dhatu.sanadiPratyayas.isNotEmpty()) return emptyList()
        val subantas = vakya.padas.filterIsInstance<SubantaPada>()
        val whole = subantas.firstOrNull { it.only(Vibhakti.DVITIYA) } ?: return emptyList()
        if (subantas.none { it.only(Vibhakti.TRTIYA) } || subantas.none { it.only(Vibhakti.CHATURTHI) }) return emptyList()
        val (span, text) = written(source, whole) ?: return emptyList()
        return listOf(PrakriyaDiagnostic(span.start, span.endExclusive - span.start,
            "A slice is written with a genitive whole, an ablative start and a पर्यन्तम् end (§7.9).",
            PrakriyaDiagnosticSeverity.WARNING, code = SLICE, offendingText = text))
    }

    private fun foldStart(source: String, invocation: Invocation): List<PrakriyaDiagnostic> {
        val vakya = invocation.vakya as? AkhyataVakya ?: return emptyList()
        if (!FoldStart.isFold(vakya.tinganta)) return emptyList()
        val first = vakya.padas.filterIsInstance<SubantaPada>().firstOrNull { it.sup.text in setOf("ङे", "भ्याम्", "भ्यस्") } ?: return emptyList()
        val (span, text) = written(source, first) ?: return emptyList()
        if (source.substring(span.endExclusive).trimStart().startsWith("आङ्")) return emptyList()
        val fix = text.replace(Regex("""\+\s*ङे$"""), "+ ङसिँ") + " आङ् + रभँ + ल्यप्"
        return listOf(PrakriyaDiagnostic(span.start, span.endExclusive - span.start,
            "A fold begins from its first value, in the ablative with आरभ्य (§7.6): $fix.",
            PrakriyaDiagnosticSeverity.WARNING, replacement = fix, code = FOLD_START, offendingText = text))
    }

    private fun argumentLabels(source: String, invocation: Invocation, parameters: Set<String>): List<PrakriyaDiagnostic> {
        if (parameters.isEmpty()) return emptyList()
        // Only a procedure call: कृ with the procedure in the instrumental (§11.3), not a genitive whole (युगलस्य प्रथमम्).
        val vakya = invocation.vakya as? AkhyataVakya ?: return emptyList()
        if (vakya.tinganta.dhatu.mulaDhatu !in setOf("डुकृञ्", "कृ", "कृञ्")) return emptyList()
        if (vakya.padas.none { (it as? SubantaPada)?.only(Vibhakti.TRTIYA) == true }) return emptyList()
        val padas = invocation.vakya.padas
        return padas.withIndex().mapNotNull { (index, pada) ->
            val label = pada as? SubantaPada ?: return@mapNotNull null
            if (!label.only(Vibhakti.SASTHI) || label.stem() !in parameters) return@mapNotNull null
            if ((padas.getOrNull(index + 1) as? SubantaPada)?.only(Vibhakti.DVITIYA) != true) return@mapNotNull null
            val (span, text) = written(source, label) ?: return@mapNotNull null
            val fix = text.replace(Regex("""\+\s*ङस्$"""), "+ ङि").takeIf { it != text }
            PrakriyaDiagnostic(span.start, span.endExclusive - span.start,
                "An argument is named by its slot in the locative (§11.3): ${fix ?: "write the slot with ङि"}.",
                PrakriyaDiagnosticSeverity.WARNING, replacement = fix, code = ARGUMENT_LABEL, offendingText = text)
        }
    }
}
