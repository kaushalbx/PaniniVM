package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.taddhitaJunction
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.9 पदान्तस्यान्यतरस्याम्: श्वापदम्, शौवापदम्. */
object PadantasyanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.9", text = "पदान्तस्यान्यतरस्याम्",
    hindiExplanation = "पद शब्द अन्त वाले श्वादि को विकल्प से औ आगम नहीं होता।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = false, kramaValue = 730009,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.4"),
), DerivationSutra {
    override val hasAlternatives = true


    override fun matches(context: DerivationState) = context.taddhitaJunction()?.let { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && sutra !in context.appliedSutras && it.stem.surface == "श्वपद" } == true && "7.3.4" !in context.appliedSutras

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra).blockSutra("7.3.4", number), "7.3.9 withholds the औ of 7.3.4.")

    /** With the औ the long vowel of श्वा, which 6.3.137 gives the word, stands after it: शौवापदम्. */
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(state.taddhitaJunction()).stem
        val long = setOf("7.2.117", "7.2.118").fold(state.replaceTermVarnaRange(stem.id, 1, 2, listOf(Svara.AU, Vyanjana.VA, Svara.AA), emptyMap(), "7.3.4")) { now, other -> now.blockSutra(other, "7.3.4") }
        return listOf(apply(state), DerivationChange(long.blockSutra("7.3.4", number), "7.3.9 is optional, so 7.3.4 puts औ before the व् of श्वन्."))
    }
}
