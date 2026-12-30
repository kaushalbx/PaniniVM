package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.36 वत्सशालाभिजिदश्वयुक्छतभिषजो वा: वत्सशाल, वात्सशाल, अभिजित्, आभिजित, शतभिषज्, शातभिषज. */
object VatsashalabhijidashvayukchatabhishSutra : TaddhitaLukSutra(
    "4.3.36", "वत्सशालाभिजिदश्वयुक्छतभिषजो वा",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    setOf(DerivationalMeaning.JATA), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("वत्सशाल", "वत्सशाला", "अभिजित्", "अश्वयुज्", "शतभिषज्")
}
