package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.15 अनुग्वलंगामी: अनुगवीन, a cowherd. */
object AnugvAlamgamiSutra : TaddhitaAffixSutra(
    "5.2.15", "अनुग्वलंगामी",
    "अनुगु से भली भाँति जाने वाले के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.GAMIN), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अनुगु")
}
