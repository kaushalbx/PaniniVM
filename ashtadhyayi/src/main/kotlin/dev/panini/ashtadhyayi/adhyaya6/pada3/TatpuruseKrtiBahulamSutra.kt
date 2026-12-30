package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

import dev.panini.sutra.SamasaSutra

/**
 * Sūtra 6.3.14: तत्पुरुषे कृति बहुलम्.
 * Prescribes Aluk of Saptamī (7th case) in a Tatpuruṣa compound before a Kṛdanta uttarapada.
 * Examples: सरसिजम्, मनसिजः.
 */
object TatpuruseKrtiBahulamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.14",
    text = "तत्पुरुषे कृति बहुलम्",
    hindiExplanation = "कृदन्त उत्तरपद परे होने पर तत्पुरुष में सप्तमी विभक्ति का अलुक् (अलोप) बहुलता से होता है (उदा. सरसिजम्)।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630014,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.ALUK_TATPURUSA,
), SamasaSutra, dev.panini.sutra.UniversalSamasaTransformation {
    /** Words cited with the ending they keep. */
    private val withEnding = setOf("सरसि", "मनसि", "खे", "हृदि")
    /** बहुलम्: where the ending stays is known from the usage; कुरुचर loses it. */
    private val keeps = setOf("स्तम्ब रम", "कर्ण जप", "सरस् ज", "सरस् रुह", "मनस् ज", "हृद् स्पृश्", "ख चर", "वन चर", "पङ्क रुह", "अग्र सर")

    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        val (first, second) = context.padas
        if (context.samasaType == SamasaType.ALUK_TATPURUSA) return first.upadesha in withEnding
        return context.samasaType in setOf(SamasaType.TATPURUSA, SamasaType.UPAPADA_TATPURUSA) && first.vibhakti == dev.panini.core.Vibhakti.SAPTAMI &&
            "${first.upadesha} ${second.upadesha}" in keeps && !NensiddhabadhnatishuCaSutra.matches(context) && !StheCaBhashayamSutra.matches(context)
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val stem = context.padas.joinToString("") { it.upadesha }
        return SamasaRuleResult.Formed(
            compoundStem = stem,
            explanation = "6.3.14 (तत्पुरुषे कृति बहुलम्) keeps the सप्तमी of the first member of '$stem'.",
            keptCase = dev.panini.core.Vibhakti.SAPTAMI.takeIf { context.samasaType != SamasaType.ALUK_TATPURUSA },
        )
    }
}
