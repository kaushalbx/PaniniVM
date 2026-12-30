package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.69 सनिं ससनिवांसम्: अञ्जिस्वानग्ने सनिं ससनिवांसम्: इट्, and neither ए nor the loss of the doubling; in speech सेनिवांसम्. */
object SanimSasanivamsamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.69", text = "सनिं ससनिवांसम्",
    hindiExplanation = "वेद में सनिम् के साथ सन् से ससनिवांसम् निपातन है।",
    type = SutraType.APAVADA, chapter = 7, pada = 2, optional = false, kramaValue = 720069,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.120", "7.2.67"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.SANIM_PURVA) && context.kvasuAwaitingIt()?.let { context.terms[it - 1].sourceDhatuId in setOf("01.0535", "08.0002") } == true

    override fun apply(context: DerivationState) = DerivationChange(context.insertKvasuIt(requireNotNull(context.kvasuAwaitingIt()), sutra), "7.2.69 gives क्वसु its इट् after the doubled सन्.")
}
