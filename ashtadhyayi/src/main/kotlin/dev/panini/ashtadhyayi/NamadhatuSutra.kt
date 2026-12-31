package dev.panini.ashtadhyayi

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** A sūtra of 3.1.8–3.1.21 that makes a root of a noun: after the stems that [takes] names, [affix] comes in the sense [meaning]. */
abstract class NamadhatuSutra(
    number: String, text: String, hindi: String,
    val meaning: DerivationalMeaning,
    val affix: String,
    blocks: Set<String> = emptySet(),
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi, type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = false,
    kramaValue = 310000 + placeOf(number).substringAfterLast('.').toInt(), role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, blocks = blocks,
), DerivationSutra {
    override val source: dev.panini.sutra.runtime.SutraSource? get() = vartikaSource(number, text) ?: super.source

    abstract fun takes(stem: String, context: DerivationState): Boolean

    /** The pada of the verb: ātmanepada by a ङ् (1.3.12), either after णिच् (1.3.74), else parasmaipada (1.3.78). */
    open fun pada(stem: String): dev.panini.core.PadaType = when {
        affix in setOf("क्यङ्", "णिङ्") -> dev.panini.core.PadaType.ATMANEPADA
        affix == "णिच्" -> dev.panini.core.PadaType.UBHAYAPADA
        else -> dev.panini.core.PadaType.PARASMAIPADA
    }

    private fun stem(context: DerivationState) = context.terms.singleOrNull()?.takeIf {
        it.kind == TermKind.PRATIPADIKA && HasRequestedMeaning(meaning).matches(context) && takes(it.upadesha, context) }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.copy(terms = context.terms + DerivationTerm("${stem.id}-kyan", affix, TermKind.PRATYAYA, upadesha = affix, createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "$number adds $affix to ${stem.surface}.")
    }
}

/**
 * णाविष्ठवत् प्रातिपदिकस्य (vārttika on 6.4.155): before the णिच् or णिङ् of a noun its टि goes, as before इष्ठन्: मुण्ड + इ, मुण्डयति. The lost अ still counts (1.1.57), so the
 * vowel before it is not lengthened: कलयति.
 */
internal fun DerivationState.nounBeforeNi(): DerivationTerm? = terms.takeIf { it.size == 2 }?.let { (stem, affix) ->
    stem.takeIf { "vartika:3.1.25:apuk" !in appliedSutras && !dev.panini.ashtadhyayi.vartika.adhyaya3.pada1.ArthaVedaSatyanamApugVartika.matches(this) && it.kind == TermKind.PRATIPADIKA && affix.upadesha in setOf("णिच्", "णिङ्") && !affix.itProcessingPending && affix.varnas.firstOrNull() == Svara.I } }
