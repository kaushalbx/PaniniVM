package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.2: पीतक, dyed yellow. */
object PitatKanVartika : TaddhitaAffixSutra(
    "vartika:4.2.2:pitat-kan", "पीतात् कन् वक्तव्यः",
    "पीत से रँगा हुआ अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.RAKTA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पीत")
}
