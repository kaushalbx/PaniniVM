package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.ADHYANA
import dev.panini.derivation.DerivationalEnvironment.KARMA_KARTA_NAU

/** 1.3.67 णेरणौ यत्कर्म णौ चेत्स कर्तानाध्याने: आरोहयते हस्ती स्वयमेव, दर्शयते राजा; not of longing, स्मरयत्येनं वनगुल्मः. */
object NeranauYatkarmaNauCetsaKartanadhyaneSutra : PadaSutra("1.3.67", "णेरणौ यत्कर्म णौ चेत्स कर्तानाध्याने",
    "अण्यन्त का कर्म यदि ण्यन्त में कर्ता हो तो ण्यन्त से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.sanadi == listOf("णिच्") && c.says(KARMA_KARTA_NAU) && !c.says(ADHYANA) }
}
