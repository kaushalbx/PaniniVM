package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.60: ऐतिहासिक, पौराणिक by the words themselves; यावक्रीतिक and वासवदत्तिक by the name of the
 * story or tale. The names are those of the Kāśikā. */
object AkhyanakhyayiketihasapuranebhyahVartika : TaddhitaAffixSutra(
    "vartika:4.2.60:akhyanadi", "आख्यानाख्यायिकेतिहासपुराणेभ्यष्ठग् वक्तव्यः",
    "आख्यान और आख्यायिका के नामों से तथा इतिहास, पुराण से उसे पढ़ता या जानता है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.ADHYAYANA_VEDANA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("इतिहास", "पुराण", "यवक्रीत", "वासवदत्ता", "सुमनोत्तरा")
}
