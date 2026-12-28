package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.150 जुचङ्क्रम्यदन्द्रम्यसृगृधिज्वलशुचलषपतपदः: सरण, ज्वलन, शोचन. */
object JucankramyadandramyaYucSutra : KrtAffixSutra(
    "3.2.150", "जुचङ्क्रम्यदन्द्रम्यसृगृधिज्वलशुचलषपतपदः",
    "सृ, गृध्, ज्वल्, शुच्, लष्, पत्, पद् से शील अर्थ में युच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("युच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("जु", "सृ", "गृध्", "ज्वल्", "शुच्", "लष्", "पत्", "पद्")
}
