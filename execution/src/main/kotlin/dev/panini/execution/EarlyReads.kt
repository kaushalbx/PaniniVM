package dev.panini.execution

import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.NumeralAstNormalizer
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.depthFirst
import dev.panini.vyakaranam.ast.grammaticalInvocations

/**
 * A name the script stores into (रहस्ये स्थापय, रहस्याय देहि) but mentions first in a sentence that reads it.
 * Until it is set the word stands for itself (स्वं रूपं शब्दस्य 1.1.68), so the read yields the word, not a value.
 *
 * Only the top level is examined, and only a first mention that cannot introduce the name: a nominative may
 * declare it or bind it as a member, and a locative or dative may set it. A name a procedure also sets is left alone.
 */
internal object EarlyReads {
    const val CODE = "READ_BEFORE_SET"

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        val script = statements.filterIsInstance<PvmScriptStatement.Sentence>().flatMap(::invocations)
        val setByProcedures = statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>()
            .flatMap { it.body }.flatMap(::invocations).flatMapTo(mutableSetOf(), ::targets)
        // A loop's member is set by the loop.
        val members = statements.filterIsInstance<PvmScriptStatement.Sentence>().flatMapTo(mutableSetOf()) { sentence ->
            sentence.program?.depthFirst().orEmpty().filterIsInstance<dev.panini.vyakaranam.ast.ForEach>()
                .flatMap { loop -> listOf(loop.member) + loop.companions.map { it.member } }.mapNotNull(::name).toList() }
        val names = script.flatMapTo(mutableSetOf(), ::targets) - setByProcedures - members
        val seen = mutableSetOf<String>()
        return script.flatMap { invocation ->
            val mentions = nominals(invocation).mapNotNull { pada -> name(pada)?.let { it to pada } }
                .filter { it.first in names }
            mentions.groupBy({ it.first }, { it.second }).filterKeys(seen::add).mapNotNull { (name, padas) ->
                val read = padas.firstOrNull(::onlyReads) ?: return@mapNotNull null
                // Declared or bound in the same sentence: a nominative beside the read.
                if (padas.any { it.sup.supports(Vibhakti.PRATHAMA) }) return@mapNotNull null
                if (name !in targets(invocation) && padas.any { !onlyReads(it) }) return@mapNotNull null
                val span = read.sourceSpan ?: return@mapNotNull null
                PrakriyaDiagnostic(
                    offset = span.start,
                    length = span.endExclusive - span.start,
                    message = "'$name' is read before it is set, so here it is only the word itself.",
                    severity = PrakriyaDiagnosticSeverity.WARNING,
                    code = CODE,
                    offendingText = source.substring(span.start, span.endExclusive),
                )
            }
        }
    }

    private fun invocations(sentence: PvmScriptStatement.Sentence): List<Invocation> =
        sentence.program?.grammaticalInvocations().orEmpty()

    private fun nominals(invocation: Invocation): List<SubantaPada> = invocation.vakya.padas.flatMap { pada ->
        when (pada) {
            is SubantaPada -> listOf(pada)
            is SamuccitaSubanta -> pada.members.filterIsInstance<SubantaPada>()
            else -> emptyList()
        }
    }

    private fun name(pada: SubantaPada): String? {
        val stem = pada.pratipadika as? MulaPratipadika ?: return null
        return stem.text.takeIf { stem.vikaras.isEmpty() && it != "फल" && !isNumeral(stem) }
    }

    /** A numeral written wrongly (त्रयोदशन्) is reported elsewhere; here it only is no name. */
    private fun isNumeral(stem: MulaPratipadika): Boolean =
        runCatching { NumeralAstNormalizer.resolve(stem) != null }.getOrDefault(true)

    /** The names the sentence's verb stores into. */
    private fun targets(invocation: Invocation): List<String> {
        val verb = (invocation.vakya as? AkhyataVakya)?.tinganta ?: return emptyList()
        val case = when (verb.canonicalDhatuIdentity()) {
            CanonicalDhatuIdentity.STHA -> Vibhakti.SAPTAMI.takeIf { verb.dhatu.sanadiPratyayas.isNotEmpty() }
            CanonicalDhatuIdentity.DA -> Vibhakti.CHATURTHI
            else -> null
        } ?: return emptyList()
        // Several such words leave the destination unclear (a prior action may own one), so none is assumed.
        return listOfNotNull(nominals(invocation).singleOrNull { it.sup.supports(case) }?.let(::name))
    }

    private fun onlyReads(pada: SubantaPada): Boolean =
        listOf(Vibhakti.PRATHAMA, Vibhakti.CHATURTHI, Vibhakti.SAPTAMI).none { pada.sup.supports(it) }
}
