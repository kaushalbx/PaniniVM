package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.155 टेः: the ṭi goes before इष्ठन्, इमनिच् and ईयसुन्: प्रथिमन्, महिमन्, लघिमन्. */
object TerIshthemeyassuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.155", text = "टेः",
    hindiExplanation = "इष्ठन्, इमनिच्, ईयसुन् परे भसंज्ञक की टि का लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640155,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.144", "6.4.146", "6.4.148", "6.4.48", "7.2.115", "7.2.116"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas && sutra !in it.stem.establishedBySutras && sutra !in state.appliedSutras && it.stem.svaraCount() > 1 }

    /** `NavIshthavatVartika`: मुण्डयति, पटयति; a stem of one vowel keeps it (6.4.163): स्रजयति. */
    private fun beforeNi(state: DerivationState) = state.nounBeforeNi()?.takeIf { sutra !in state.appliedSutras && it.svaraCount() > 1 }

    override fun matches(context: DerivationState) = target(context) != null || beforeNi(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        beforeNi(context)?.let { return DerivationChange(context.deleteTermVarnas(it.id, it.tiIndex(), it.varnas.size - it.tiIndex(), sutra), "6.4.155 (vārttika) drops the टि of ${it.surface} before णि.") }
        val at = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.tiIndex(), at.stem.varnas.size - at.stem.tiIndex(), sutra), "6.4.155 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
