package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.3.64 त्वे च: before त्व the ई or आ of a feminine is short, freely, and only in the Veda: अजत्वम् or अजात्वम्, रोहिणित्वम् or रोहिणीत्वम्. */
object TveCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.64", text = "त्वे च",
    hindiExplanation = "त्व परे ङी और आप् को बहुल करके ह्रस्व होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 3, optional = true, kramaValue = 630064,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun stem(context: DerivationState) = context.newTaddhita()?.takeIf { (stem, affix) -> sutra !in context.appliedSutras && affix.upadesha == "त्व" &&
        context.says(DerivationalEnvironment.CHANDAS) && stem.varnas.last() in setOf(Svara.AA, Svara.II) }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf((stem.varnas.last() as Svara).toHrasva()), sutra), "6.3.64 shortens the feminine affix before त्व.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.3.64 declined.", applied = false))
}
