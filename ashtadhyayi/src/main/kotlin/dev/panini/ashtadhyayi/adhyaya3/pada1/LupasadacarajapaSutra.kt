package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.24 लुपसदचरजपजभदहदशगॄभ्यो भावगर्हायाम्: गर्हितं लुम्पति, लोलुप्यते; सासद्यते, चञ्चूर्यते, जञ्जप्यते, दन्दह्यते, दन्दश्यते, निजेगिल्यते; never for doing it often: भृशं लुम्पति. */
object LupasadacarajapaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.24", text = "लुपसदचरजपजभदहदशगॄभ्यो भावगर्हायाम्",
    hindiExplanation = "लुप्, सद्, चर्, जप्, जभ्, दह्, दश्, गॄ से क्रिया की निन्दा में ही यङ् होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310024,
    role = SutraRole.Niyama, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.22", "3.1.25", "3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81"),
), DerivationSutra {
    private val roots = setOf("लुप्", "सद्", "चर्", "जप्", "जभ्", "दह्", "दंश्", "दन्श्", "दश्", "गॄ")
    fun names(root: String?) = root in roots

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.BHAVA_GARHA) && context.terms.last().kind == TermKind.PRATYAYA && DhatorEkayacoHaladerKriyasamabhihareYangSutra.matches(context) &&
        names(context.terms.first { it.kind == TermKind.DHATU }.varnas.toDevanagari())

    override fun apply(context: DerivationState) = DerivationChange(DhatorEkayacoHaladerKriyasamabhihareYangSutra.apply(context).state, "$number gives यङ् (BHAVA_GARHA).")
}
