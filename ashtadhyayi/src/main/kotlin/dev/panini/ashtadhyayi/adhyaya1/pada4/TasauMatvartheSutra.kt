package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.19 तसौ मत्वर्थे: before an affix of मतुप् sense a stem in त् or स् is भ, not a pada: यशस्विन्, विद्युत्वत्. */
object TasauMatvartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.19", text = "तसौ मत्वर्थे",
    hindiExplanation = "मत्वर्थीय प्रत्यय परे तकारान्त और सकारान्त भसंज्ञक होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140019,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("1.4.17"),
), DerivationSutra {
    internal fun applies(at: TaddhitaJunction, state: DerivationState) = (state.context.requestedMeaning in setOf(DerivationalMeaning.MATVARTHA, DerivationalMeaning.MATVARTHA_SAMJNA) || at.affix.upadesha == "ड्मतुँप्") &&
        // महिष्मत्, a place-name of 4.2.87, keeps its ष् as the word is handed down.
        (at.stem.varnas.lastOrNull() in setOf(Vyanjana.TA, Vyanjana.SA) || at.affix.upadesha == "ड्मतुँप्" && at.stem.varnas.lastOrNull() == Vyanjana.SSA)

    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { applies(it, state) && !state.hasSamjna(it.stem, Samjna.BHA) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.copy(samjnas = context.samjnas.filterNot { it.targetId == at.stem.id && it.samjna == Samjna.PADA }.toSet())
            .withSamjnas(setOf(SamjnaAssignment(at.stem.id, Samjna.BHA))), "1.4.19 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
