package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.144 किंवृत्ते लिङ्लृटौ: को नाम वृषलो यं तत्रभवान् याजयेत्, याजयिष्यति. */
object KimvrtteLinglrtauSutra : LakaraSutra(
    "3.3.144", "किंवृत्ते लिङ्लृटौ",
    "निन्दा में किम् के रूप के योग में लिङ् और लृट् होते हैं।",
    setOf(Lakara.LING, Lakara.LRT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.GARHA) && ask.beside(LakaraUpapada.KIMVRTTA)
}
