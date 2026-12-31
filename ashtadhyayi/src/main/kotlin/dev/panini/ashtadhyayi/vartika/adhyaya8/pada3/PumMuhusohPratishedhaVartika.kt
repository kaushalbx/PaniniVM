package dev.panini.ashtadhyayi.vartika.adhyaya8.pada3

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource


/** Vārttika on 8.3.41: no ष् for the visarga of पुंस् and मुहुस्: पुंस्कामा, मुहुःकामा. */
object PumMuhusohPratishedhaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.3.41:pum-muhusoh", text = "पुम्मुहुसोः प्रतिषेधो वक्तव्यः",
    hindiExplanation = "पुंस् और मुहुस् के विसर्ग को ष् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 3, optional = false, kramaValue = 830041,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.PADA_BOUNDARY,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.3.41", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.3.41.htm")

    private val words = listOf("मुहुस्", "पुंस्", "पुम्स्")

    internal fun forbids(left: DerivationTerm) = VartikaSetting.on && (left.upadesha in words)

    /** 8.3.41 and 8.3.45 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 8.3.41.")
}
