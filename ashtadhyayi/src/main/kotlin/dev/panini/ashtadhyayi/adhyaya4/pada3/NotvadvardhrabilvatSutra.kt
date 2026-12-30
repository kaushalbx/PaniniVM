package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.151 नोत्वद्वर्ध्रबिल्वात्: मौञ्ज, वार्ध्र, बैल्व. */
object NotvadvardhrabilvatSutra : TaddhitaNishedhaSutra(
    "4.3.151", "नोत्वद्वर्ध्रबिल्वात्",
    "सूत्र में कहे शब्दों से पूर्व सूत्र का प्रत्यय या लुक् नहीं होता।",
    setOf(DerivationalMeaning.VIKARA), setOf("4.3.150"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.firstOrNull { it is dev.panini.shiksha.Svara } == dev.panini.shiksha.Svara.U || stem.isIn("वर्ध्र", "बिल्व", "गर्मुत्")
}
