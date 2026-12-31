package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: हस्तिषड्गव, अश्वषड्गव, six elephants, six horses. */
object ShattveShadgavacVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:shattve-shadgavac", "प्रकृत्यर्थस्य षट्त्वे षड्गवच्",
    "पशु के नाम से छह के अर्थ में षड्गवच् होता है।",
    setOf(DerivationalMeaning.SHATTVA), listOf("षड्गवच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हस्तिन्", "अश्व")
}
