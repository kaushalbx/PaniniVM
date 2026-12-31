package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.37: शम, दिष्टि, वितस्ति, said of what has that measure; शममात्र where the measure is in doubt. */
object PramaneLahVartika : TaddhitaLukSutra(
    "vartika:5.2.37:pramane-lah", "प्रमाणे लो वक्तव्यः",
    "प्रमाण के नाम शम, दिष्टि, वितस्ति के बाद मात्रच् का लुक् होता है।",
    setOf(DerivationalMeaning.PRAMANA), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("शम", "दिष्टि", "वितस्ति") && affix.upadesha == "मात्रच्"
}
