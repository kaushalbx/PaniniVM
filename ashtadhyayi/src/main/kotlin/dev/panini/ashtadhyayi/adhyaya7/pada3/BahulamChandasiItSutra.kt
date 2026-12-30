package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.97 बहुलं छन्दसि: आप एवेदं सलिलं सर्वमाः; गोभिरक्षाः, प्रत्यञ्चमत्साः; and अभैषीः. */
object BahulamChandasiItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.97", text = "बहुलं छन्दसि",
    hindiExplanation = "वेद में अस् और सिच् से पर अपृक्त को ईट् बहुल करके होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730097,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.96"),
), DerivationSutra {
    /** बहुलम्, as the Veda shows it: अस्, क्षर् and त्सर्. The last two go without इट् as well, by the free use of 3.1.85. */
    private val shown = setOf("02.0060", "01.0986", "01.0635")

    override val appliesByDefault = false


    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && AstiSicoPrkteSutra.target(context) != null && context.terms.any { it.sourceDhatuId in shown }

    override fun apply(context: DerivationState) = DerivationChange((context.terms.firstOrNull { it.id == "it-agama" }?.let { context.removeTerm(it.id, sutra) } ?: context).retaining(sutra), "7.3.97 leaves the ending without ईट्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.3.97 declined.", applied = false))
}
