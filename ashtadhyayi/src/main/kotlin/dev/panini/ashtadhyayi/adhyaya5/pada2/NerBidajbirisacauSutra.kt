package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.2.32 नेर्बिडज्बिरीसचौ: निबिड, निबिरीस. */
object NerBidajbirisacauSutra : TaddhitaAffixSutra(
    "5.2.32", "नेर्बिडज्बिरीसचौ",
    "नि से नासिका के झुके होने के अर्थ में बिडच् और बिरीसच् होते हैं।",
    setOf(DerivationalMeaning.NASIKA_NATA), listOf("बिडच्", "बिरीसच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नि")
}
