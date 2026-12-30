package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.48 अभाषितपुंस्काच्च: खट्वका, खट्विका; अखट्वका, अखट्विका. */
object AbhashitapumskacCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.48", text = "अभाषितपुंस्काच्च",
    hindiExplanation = "अभाषितपुंस्क से विहित आ के स्थान में हुए अ को उदीच्यों के मत में इ नहीं होता।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730048,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, stage = SutraStage.ANGAKARYA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.44"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && PratyayasthatKatPurvasyaSutra.stem(context)?.let { context.says(DerivationalEnvironment.ABHASHITAPUMSKA) && "7.3.49" !in context.appliedSutras } == true

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra).blockSutra("7.3.44", number), "7.3.48 keeps away the इ of 7.3.44.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.3.48 declined.", applied = false))
}
