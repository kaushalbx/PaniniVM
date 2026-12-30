package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.94 गोत्राद्यून्यस्त्रियाम्: a युवन् takes his affix after the gotra name only, and a woman takes none: गार्ग्यायण from गार्ग्य. The affixes of a युवन् wait for this (see [isOneOf]). */
object GotradYunyastriyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.94", text = "गोत्राद्यून्यस्त्रियाम्",
    hindiExplanation = "युवापत्य में प्रत्यय गोत्र-प्रत्ययान्त से ही होता है, स्त्री में नहीं।",
    type = SutraType.NITYA, chapter = 4, pada = 1, optional = false, kramaValue = 410094,
    role = SutraRole.Samjna, action = SutraAction.NIYAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.context.requestedMeaning == DerivationalMeaning.YUVAN_APATYA && number !in context.activeAdhikaras &&
        !context.says(DerivationalEnvironment.STRI_APATYA) && context.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA }?.isGotra() == true

    override fun apply(context: DerivationState) = DerivationChange(context.copy(activeAdhikaras = context.activeAdhikaras + number), "4.1.94: the affix of a युवन् comes after ${context.terms.first().surface}.")
}
