package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.vartika.adhyaya6.pada4.NavIshthavatVartika
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.161 र ऋतो हलादेर्लघोः: प्रथिमन्, म्रदिमन्, द्रढिमन्; only of the six stems the Kāśikā counts out, so कृष्णिमन्. */
object RaRtoHaladerLaghohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.161", text = "र ऋतो हलादेर्लघोः",
    hindiExplanation = "हलादि अङ्ग के लघु ऋ को र आदेश होता है इष्ठन् आदि परे।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640161,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.155", "6.4.146", "6.4.148"),
), DerivationSutra {
    private val stems = setOf("पृथु", "मृदु", "भृश", "कृश", "दृढ", "परिवृढ")

    private fun target(state: DerivationState): TaddhitaJunction? = (state.bhaJunction()?.takeIf { it.affix.upadesha in ishthemeyas } ?: NavIshthavatVartika.junction(state))?.takeIf { it.stem.surface in stems }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(at.stem.id, at.stem.varnas.indexOf(Svara.R), listOf(Vyanjana.RA, Svara.A), sutra), "6.4.161 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
