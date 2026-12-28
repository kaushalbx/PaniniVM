package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.139 ग्लाजिस्थश्च क्स्नुः: ग्लास्नु, जिष्णु, स्थास्नु. */
object GlajisthashCaKsnuhSutra : KrtAffixSutra(
    "3.2.139", "ग्लाजिस्थश्च क्स्नुः",
    "ग्लै, जि, स्था और भू से शील अर्थ में क्स्नु होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("क्स्नु"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && it.root("ग्लै", "जि", "स्था", "भू")
}
