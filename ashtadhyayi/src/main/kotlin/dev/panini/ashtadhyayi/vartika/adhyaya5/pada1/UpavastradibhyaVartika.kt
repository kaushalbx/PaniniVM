package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.105: औपवस्त्र, प्राशित्र. */
object UpavastradibhyaVartika : TaddhitaAffixSutra(
    "vartika:5.1.105:upavastradibhyah", "तदस्य प्रकरण उपवस्त्रादिभ्य उपसंख्यानम्",
    "उपवस्तृ आदि से इसका समय आ गया है के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.PRAPTAM), listOf("अण्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उपवस्तृ", "प्राशितृ")
}
