package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.7 अषडक्षाशितङ्ग्वलंकर्मालंपुरुषाध्युत्तरपदात्खः: अषडक्षीण, अलंकर्मीण, अलंपुरुषीण, राजाधीन. */
object AshadakshashitangvSutra : TaddhitaAffixSutra(
    "5.4.7", "अषडक्षाशितङ्ग्वलंकर्मालंपुरुषाध्युत्तरपदात्खः",
    "अषडक्ष, आशितङ्गु, अलंकर्मन्, अलंपुरुष और अधि अन्त वाले से स्वार्थ में ख होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अषडक्ष", "आशितङ्गु", "अलंकर्मन्", "अलंपुरुष") || stem.endsWith("अधि") || stem.endsWith("ाधि")
}
