package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource


/** Vārttika on 8.4.6: no ण् for the न् of वन after इरिका and the like: इरिकावनम्, तिमिरवनम्. */
object IrikadibhyahPratishedhaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.6:irikadibhyah", text = "इरिकादिभ्यः प्रतिषेधो वक्तव्यः",
    hindiExplanation = "इरिका आदि के बाद वन के न् को ण् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840006,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.PADA_BOUNDARY,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.6", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.4.6.htm")

    private val irikadi = listOf("इरिका", "तिमिर").map { it.toVarnas() }

    internal fun forbids(left: DerivationTerm) = VartikaSetting.on && (left.varnas in irikadi)

    /** 8.4.6 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 8.4.6.")
}
