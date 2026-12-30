package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.59 मतौ छः सूक्तसाम्नोः: अच्छावाकीय, मित्रावरुणीय, यज्ञायज्ञीय, वारवन्तीय, कयाशुभीय. */
object MatauChahSuktasamnohSutra : TaddhitaAffixSutra(
    "5.2.59", "मतौ छः सूक्तसाम्नोः",
    "सब शब्दों से सूत्र के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.SUKTA_SAMAN, DerivationalMeaning.ADHYAYA_ANUVAKA), listOf("छ"), general = true,
)
