package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.27 प्रे द्रुस्तुस्रुवः: प्रद्राव, प्रस्ताव, प्रस्राव. */
object PreDrustusruvahSutra : KrtAffixSutra(
    "3.3.27", "प्रे द्रुस्तुस्रुवः",
    "प्र-पूर्वक द्रु, स्तु, स्रु से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("द्रु", "स्तु", "स्रु")
}
