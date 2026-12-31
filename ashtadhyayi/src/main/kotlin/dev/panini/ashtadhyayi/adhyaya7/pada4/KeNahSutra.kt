package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.13 केऽणः: a final आ, ई or ऊ is short before an affix that is क: नैषादकर्षुक. Not before कप् (7.4.14).
 */
object KeNahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.13",
    text = "केऽणः",
    hindiExplanation = "क प्रत्यय परे होने पर अण् (आ, ई, ऊ) को ह्रस्व होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740013,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val short: Map<Varna, Varna> = mapOf(Svara.AA to Svara.A, Svara.II to Svara.I, Svara.UU to Svara.U)

    /** अभीक is given whole by 5.2.74, and तूष्णीक has its long vowel in the vārttika that teaches it. */
    private fun target(state: DerivationState) = state.taddhitaJunction()?.takeIf {
        it.affix.varnas == listOf(Vyanjana.KA, Svara.A) && !NaKapiSutra.bars(it.affix) && it.stem.varnas.last() in short && "5.2.74" !in state.appliedSutras && it.affix.createdBySutra != "vartika:5.3.71:shile-ko-malopah" }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context)).stem
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(short.getValue(stem.varnas.last())), sutra), "7.4.13 shortens the final of ${stem.surface} before क.")
    }
}
