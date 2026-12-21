package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.sutra.*

/** 7.4.77 अर्तिपिपर्त्योश्च: in श्लु the abhyāsa of ऋ and पॄ takes इ: पिपर्ति. It sets aside 7.4.66. इयर्ति. */
object ArtipipartyoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.77", text = "अर्तिपिपर्त्योश्च",
    hindiExplanation = "श्लु में ऋ और पॄ धातु के अभ्यास को इकार होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740077,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DHATU, blocks = setOf("7.4.66"),
), DerivationSutra {
    /** The abhyāsa and its vowel index while that vowel is still ऋ/ॠ. */
    internal fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        if (context.effectiveContext.rupa.lakara in setOf(null, Lakara.LIT)) return null
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.gana != DhatuGana.JUHOTYADI || root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } !in setOf("पॄ", "पृ", "ऋ")) return null
        val at = abhyasa.varnas.indexOfFirst { it == Svara.R || it == Svara.RR }
        return if (at < 0) null else abhyasa to at
    }

    override fun matches(context: DerivationState) = target(context) != null

    private fun root(context: DerivationState) = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }.surface

    override fun apply(context: DerivationState): DerivationChange {
        val (abhyasa, at) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(abhyasa.id, at, listOf(Svara.I), sutra),
            "7.4.77 gives the abhyāsa of ${root(context)} the vowel इ in श्लु.")
    }
}
