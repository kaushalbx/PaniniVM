package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.146 किंकिलास्त्यर्थेषु लृट्: किंकिल नाम तत्रभवान् वृषलं याजयिष्यति; अस्ति नाम तत्रभवान् वृषलं याजयिष्यति. */
object KimkilastyartheshuLrtSutra : LakaraSutra(
    "3.3.146", "किंकिलास्त्यर्थेषु लृट्",
    "असम्भावना और अक्षमा में किंकिल और अस्त्यर्थक के योग में लृट् होता है।",
    setOf(Lakara.LRT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.ANAVAKLPTI) && (ask.beside("किंकिल") || ask.beside(LakaraUpapada.ASTYARTHA))
}
