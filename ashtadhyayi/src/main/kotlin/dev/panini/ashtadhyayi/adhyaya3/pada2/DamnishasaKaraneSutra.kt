package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.182 दाम्नीशसयुयुजस्तुतुदसिसिचमिहपतदशनहः करणे: दात्र, नेत्र, शस्त्र. */
object DamnishasaKaraneSutra : KrtAffixSutra(
    "3.2.182", "दाम्नीशसयुयुजस्तुतुदसिसिचमिहपतदशनहः करणे",
    "दाप्, नी, शस्, यु, युज्, स्तु, तुद्, सि, सिच्, मिह्, पत्, दंश्, नह् से करण में ष्ट्रन् होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("ष्ट्रन्"),
) {
    override fun applies(it: KrtAsk) = it.root("दा", "नी", "शस्", "यु", "युज्", "स्तु", "तुद्", "सि", "सिच्", "मिह्", "पत्", "दंश्", "नह्") && it.pres.isEmpty()
}
