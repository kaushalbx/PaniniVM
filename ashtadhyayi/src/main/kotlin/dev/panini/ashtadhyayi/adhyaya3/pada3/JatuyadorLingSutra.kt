package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.147 जातुयदोर्लिङ्: जातु तत्रभवान् वृषलं याजयेत्, यन्नाम तत्रभवान् वृषलं याजयेत्. */
object JatuyadorLingSutra : LakaraSutra(
    "3.3.147", "जातुयदोर्लिङ्",
    "असम्भावना और अक्षमा में जातु, यद् के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.ANAVAKLPTI) && ask.beside("जातु", "यद्")
}
