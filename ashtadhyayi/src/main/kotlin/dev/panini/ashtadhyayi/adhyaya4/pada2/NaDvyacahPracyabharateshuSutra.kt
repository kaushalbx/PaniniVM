package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.113 न द्व्यचः प्राच्यभरतेषु: पैङ्गीय, काशीय. */
object NaDvyacahPracyabharateshuSutra : TaddhitaNishedhaSutra(
    "4.2.113", "न द्व्यचः प्राच्यभरतेषु",
    "सूत्र में कहे शब्दों से पूर्व सूत्र का प्रत्यय या लुक् नहीं होता।",
    TaddhitaArtha.shaishika, setOf("4.2.112"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("इञ्") && stem.svaraCount() == 2 && state.says(DerivationalEnvironment.PRACYA_BHARATA)
}
