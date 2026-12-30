package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.49 आदाचार्याणाम्: खट्वाका, अखट्वाका, परमखट्वाका. */
object AdAcaryanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.49", text = "आदाचार्याणाम्",
    hindiExplanation = "आचार्यों के मत में अभाषितपुंस्क से विहित आ के स्थान में हुए अ को आ होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730049,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, stage = SutraStage.ANGAKARYA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.44", "7.3.48"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && PratyayasthatKatPurvasyaSutra.stem(context)?.let { context.says(DerivationalEnvironment.ABHASHITAPUMSKA) && "7.3.48" !in context.appliedSutras } == true

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(PratyayasthatKatPurvasyaSutra.stem(context)).let { context.replaceTermVarna(it.id, it.varnas.size - 3, listOf(Svara.AA), sutra) }, "7.3.49 keeps away the इ of 7.3.44.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.3.49 declined.", applied = false))
}
