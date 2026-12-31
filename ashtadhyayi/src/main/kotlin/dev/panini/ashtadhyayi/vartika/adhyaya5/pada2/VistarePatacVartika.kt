package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: अविपट, sheep spread out. */
object VistarePatacVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:vistare-patac", "विस्तारे पटज् वक्तव्यः",
    "अवि से विस्तार अर्थ में पटच् होता है।",
    setOf(DerivationalMeaning.VISTARA), listOf("पटच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अवि")
}
