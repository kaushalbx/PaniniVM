package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.174 क्तिच्क्तौ च संज्ञायाम्: तनुतात् तन्तिः, सनुतात् सातिः, भवतात् भूतिः; देवा एनं देयासुर्देवदत्तः. */
object KticktauCaSamjnayamSutra : KrtAffixSutra(
    "3.3.174", "क्तिच्क्तौ च संज्ञायाम्",
    "आशीर्वाद में, नाम होने पर, क्तिच् और क्त होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क्तिच्", "क्त"), bars = setOf("*"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.ASHIH) && it.says(DerivationalEnvironment.SAMJNA)
    override fun affixesFor(ask: KrtAsk) = listOf(if (ask.root("दा") && ask.up("देव")) "क्त" else "क्तिच्")
}
