package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.11 कर्तुः क्यङ् सलोपश्च, with आचारे from 3.1.10: after a stem naming the standard an agent behaves like (`ACARA`), क्यङ् comes:
 * श्येन इव आचरति काकः, श्येनायते; कुमुदं पुष्करायते (Kāśikā). The सलोप is a settled option (Kāśikā): always in ओजस् and अप्सरस्, ओजायते,
 * अप्सरायते; optionally in पयस्, पयायते or पयस्यते; in no other word.
 *
 * Vārttika: `AcareKvipVartika`.
 */
object KartuhKyangSalopashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.11",
    text = "कर्तुः क्यङ् सलोपश्च",
    hindiExplanation = "उपमान कर्ता से आचार के अर्थ में क्यङ् प्रत्यय होता है: श्येनायते (काकः), पुष्करायते (कुमुदम्)।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310011,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? {
        if (!HasRequestedMeaning(DerivationalMeaning.ACARA).matches(context) || dev.panini.ashtadhyayi.vartika.adhyaya3.pada1.AcareKvipVartika.asked(context)) return null
        return context.terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    /** The words that lose their स्, and whether they always do. */
    private val salopa = mapOf("ओजस्" to true, "अप्सरस्" to true, "पयस्" to false)

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(stem(state))
        val added = withKyang(state)
        val always = salopa.entries.firstOrNull { it.key.toVarnas() == stem.varnas }?.value ?: return listOf(added)
        val lost = DerivationChange(added.state.deleteTermVarnas(stem.id, stem.varnas.lastIndex, 1, sutra), "3.1.11 adds क्यङ् to ${stem.surface}, whose स् goes.")
        return if (always) listOf(lost) else listOf(lost, added)
    }

    private fun withKyang(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        val kyang = DerivationTerm("${stem.id}-kyan", "क्यङ्", TermKind.PRATYAYA, upadesha = "क्यङ्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(context.copy(terms = context.terms + kyang), "3.1.11 adds क्यङ् to ${stem.surface}: it behaves as ${stem.surface}.")
    }
}
