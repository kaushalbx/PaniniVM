package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.2 उगवादिभ्यो यत्: शङ्कव्य, गव्य, हविष्य. */
object UgavadibhyoYatSutra : TaddhitaAffixSutra(
    "5.1.2", "उगवादिभ्यो यत्",
    "उवर्णान्त और गवादि से प्राक्क्रीतीय अर्थों में यत् होता है।",
    TaddhitaArtha.prakkritiya, listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.lastOrNull() in setOf(dev.panini.shiksha.Svara.U, dev.panini.shiksha.Svara.UU) || stem.inGana(146) || stem.isIn("गो", "हविस्")
}
