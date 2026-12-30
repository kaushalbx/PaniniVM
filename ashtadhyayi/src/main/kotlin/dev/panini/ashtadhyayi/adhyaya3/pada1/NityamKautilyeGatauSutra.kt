package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.23 नित्यं कौटिल्ये गतौ: कुटिलं क्रामति, चङ्क्रम्यते, दन्द्रम्यते; never for going often or hard: भृशं क्रामति. */
object NityamKautilyeGatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.23", text = "नित्यं कौटिल्ये गतौ",
    hindiExplanation = "गत्यर्थक धातु से कुटिलता में ही यङ् होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310023,
    role = SutraRole.Niyama, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.22", "3.1.25", "3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81"),
), DerivationSutra {
    private val roots = setOf("क्रम्", "द्रम्", "गम्", "चर्", "व्रज्", "वञ्च्", "भ्रम्", "सृप्", "या", "अट्", "अय्", "इ", "चल्", "पत्", "धाव्")
    fun names(root: String?) = root in roots

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.KAUTILYA) && context.terms.last().kind == TermKind.PRATYAYA && DhatorEkayacoHaladerKriyasamabhihareYangSutra.matches(context) &&
        names(context.terms.first { it.kind == TermKind.DHATU }.varnas.toDevanagari())

    override fun apply(context: DerivationState) = DerivationChange(DhatorEkayacoHaladerKriyasamabhihareYangSutra.apply(context).state, "$number gives यङ् (KAUTILYA).")
}
