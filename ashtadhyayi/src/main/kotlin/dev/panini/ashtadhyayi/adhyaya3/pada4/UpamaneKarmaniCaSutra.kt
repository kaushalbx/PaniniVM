package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.45 उपमाने कर्मणि च: घृतनिधायं निहितः, सुवर्णनिधायम्, अजकनाशं नष्टः, चूडकनाशम्. */
object UpamaneKarmaniCaSutra : KrtAffixSutra(
    "3.4.45", "उपमाने कर्मणि च",
    "उपमान रूप कर्म या कर्ता उपपद रहते धातु से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.upamana
}
