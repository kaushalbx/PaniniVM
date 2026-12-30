package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.47 भस्त्रैषाजाज्ञाद्वास्वानञ्पूर्वाणामपि: भस्त्रका, भस्त्रिका; अभस्त्रका, अभस्त्रिका; अजका, अजिका; ज्ञका, ज्ञिका; स्वका, स्विका. */
object BhastraishajajnaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.47", text = "भस्त्रैषाजाज्ञाद्वास्वानञ्पूर्वाणामपि",
    hindiExplanation = "भस्त्रा, एषा, अजा, ज्ञा, द्वा, स्वा के, नञ् पूर्व होने पर भी, अ को उदीच्यों के मत में इ नहीं होता।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730047,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, stage = SutraStage.ANGAKARYA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.44"),
), DerivationSutra {
    private val words = setOf("भस्त्रक", "अभस्त्रक", "एषक", "अजक", "अनजक", "ज्ञक", "अज्ञक", "द्वक", "स्वक", "अस्वक")

    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && PratyayasthatKatPurvasyaSutra.stem(context)?.let { it.surface in words } == true

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra).blockSutra("7.3.44", number), "7.3.47 keeps away the इ of 7.3.44.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.3.47 declined.", applied = false))
}
