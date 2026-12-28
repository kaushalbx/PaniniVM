package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.43 ग्रामजनबन्धुभ्यस्तल्: ग्रामता, जनता, बन्धुता, सहायता; गजता by its vārttika. */
object GramajanabandhubhyasTalSutra : TaddhitaAffixSutra(
    "4.2.43", "ग्रामजनबन्धुभ्यस्तल्",
    "ग्राम, जन, बन्धु (सहाय, गज) से समूह अर्थ में तल् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("तल्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("ग्राम", "जन", "बन्धु", "सहाय", "गज")
}
