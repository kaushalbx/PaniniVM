package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.27 दिक्शब्देभ्यः सप्तमीपञ्चमीप्रथमाभ्यो दिग्देशकालेष्वस्तातिः: परस्तात्. */
object DikshabdebhyahSaptamipancamiprathaSutra : TaddhitaAffixSutra(
    "5.3.27", "दिक्शब्देभ्यः सप्तमीपञ्चमीप्रथमाभ्यो दिग्देशकालेष्वस्तातिः",
    "पूर्व, अधर, अवर, पर से सूत्र के अर्थ में अस्ताति होता है।",
    setOf(DerivationalMeaning.DIGDESHAKALA), listOf("अस्तातिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्व", "अधर", "अवर", "पर", "प्राच्", "प्रत्यच्", "उदच्", "अवाच्")
}
