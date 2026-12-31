package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource


/** Vārttika on 8.4.11: no ण् in युवन् and the like: आर्ययूना, क्षत्रिययूना, प्रपक्वानि, दीर्घाह्नी. */
object YuvadinamPratishedhaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.11:yuvadinam", text = "युवादीनां प्रतिषेधो वक्तव्यः",
    hindiExplanation = "युवन् आदि के न् को ण् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 8, pada = 4, optional = false, kramaValue = 840011,
    role = SutraRole.Paribhasha(), action = SutraAction.PARIBHASHA, scope = SutraScope.PADA_BOUNDARY,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.11", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.4.11.htm")

    private val yuvadi = listOf("यू", "युव", "पक्व", "अह्न", "अहन्").map { it.toVarnas() }

    internal fun forbids(right: DerivationTerm) = VartikaSetting.on && (yuvadi.any { right.varnas.take(it.size) == it })

    /** 8.4.11 asks it. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "$text acts through 8.4.11.")
}
