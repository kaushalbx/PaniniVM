package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 5.2.7 तत्सर्वादेः पथ्यङ्गकर्मपत्रपात्रं व्याप्नोति: सर्वपथीन, सर्वाङ्गीण, सर्वकर्मीण. */
object TatSarvadehPathyangaSutra : TaddhitaAffixSutra(
    "5.2.7", "तत्सर्वादेः पथ्यङ्गकर्मपत्रपात्रं व्याप्नोति",
    "सर्व से आरम्भ होने वाले पथिन्, अङ्ग, कर्मन्, पत्र और पात्र अन्त वाले पद से व्याप्त करने के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.VYAPNOTI), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.take("सर्व".toVarnas().size) == "सर्व".toVarnas() && listOf("पथ", "पथिन्", "अङ्ग", "कर्मन्", "पत्र", "पात्र").any(stem::endsWith) || stem.isIn("सर्वाङ्ग")
}
