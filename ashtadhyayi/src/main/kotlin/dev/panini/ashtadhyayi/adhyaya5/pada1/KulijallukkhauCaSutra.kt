package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.55 कुलिजाल्लुक्खौ च: द्विकुलिजिक, द्विकुलिजीन, द्विकुलिज, द्वैकुलिजिक. */
object KulijallukkhauCaSutra : TaddhitaAffixSutra(
    "5.1.55", "कुलिजाल्लुक्खौ च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ष्ठन् और ख और ठञ् होता है।",
    setOf(DerivationalMeaning.SAMBHAVATI_PACATI), listOf("ष्ठन्", "ख", "ठञ्"), lukToo = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVIGU) && stem.endsWith("कुलिज")

    override fun loses(affix: DerivationTerm) = affix.upadesha == "ठञ्"
}
