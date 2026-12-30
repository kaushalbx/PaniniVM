package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.6 किंवृत्ते लिप्सायाम्: कं भवन्तो भोजयन्ति, कं भोजयितारः, कं भोजयिष्यन्ति. */
object KimvrtteLipsayamSutra : LakaraSutra(
    "3.3.6", "किंवृत्ते लिप्सायाम्",
    "पाने की इच्छा में किम् के रूप के योग में भविष्यत् में लट् विकल्प से होता है।",
    setOf(Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.beside(LakaraUpapada.KIMVRTTA) && ask.means(LakaraArtha.LIPSA)
}
