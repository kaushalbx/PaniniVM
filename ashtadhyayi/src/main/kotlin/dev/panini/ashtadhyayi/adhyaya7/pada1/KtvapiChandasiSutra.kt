package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.38 क्त्वापि छन्दसि: कृष्णं वासो यजमानं परिधापयित्वा, प्रत्यञ्चमर्कं प्रत्यर्पयित्वा; उद्धृत्य; outside a compound अर्च्य तान् देवान् गतः. */
object KtvapiChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.38", text = "क्त्वापि छन्दसि",
    hindiExplanation = "वेद में समास में क्त्वा भी रहता है, और असमास में ल्यप् भी होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710038,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, stage = SutraStage.IT_PROCESSING, scope = SutraScope.PRATYAYA, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.37", "7.2.35", "3.4.70"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun arcya(context: DerivationState) = context.verbalRoot()?.sourceDhatuId == "01.0232" && context.terms.last().hasCurrentAffix(KrtAffix.KTVA) && !SamaseAnanpurveKtvoLyapSutra.gives(context)

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && (SamaseAnanpurveKtvoLyapSutra.gives(context) || arcya(context))

    override fun apply(context: DerivationState) = if (arcya(context)) DerivationChange(SamaseAnanpurveKtvoLyapSutra.lyap(context, sutra), "7.1.38 puts ल्यप् outside a compound too, in the Veda.")
        else DerivationChange(context.retaining(sutra), "7.1.38 leaves क्त्वा in the compound, in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.38 declined.", applied = false))
}
