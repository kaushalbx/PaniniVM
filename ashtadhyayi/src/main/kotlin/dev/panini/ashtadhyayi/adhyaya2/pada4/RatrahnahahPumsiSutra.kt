package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.*

/**
 * 2.4.29 रात्राह्नाहाः पुंसि: a compound in रात्र, अह्न or अह, made with its समासान्त, is masculine. Kāśikā: द्विरात्रः, पूर्वाह्णः, द्व्यहः. A tatpuruṣa is
 * masculine here unless another gender is stated, so the rule has work to do only in a द्विगु.
 */
object RatrahnahahPumsiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "2.4.29",
    text = "रात्राह्नाहाः पुंसि",
    hindiExplanation = "रात्र, अह्न और अह अन्त वाले समास पुंलिङ्ग होते हैं।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240029,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.DVIGU,
    samasaPriority = 20,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.DVIGU && context.padas.last().upadesha in setOf("रात्रि", "अहन्")

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.Formed(context.padas.joinToString("") { it.upadesha }, "2.4.29: a compound in रात्र, अह्न or अह is masculine.")
}
