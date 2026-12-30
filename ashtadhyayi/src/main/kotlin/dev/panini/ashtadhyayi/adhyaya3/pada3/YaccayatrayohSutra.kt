package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.148 यच्चयत्रयोः: यच्च तत्रभवान् वृषलं याजयेत्, यत्र तत्रभवान् वृषलं याजयेत्. */
object YaccayatrayohSutra : LakaraSutra(
    "3.3.148", "यच्चयत्रयोः",
    "असम्भावना और अक्षमा में यच्च, यत्र के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.ANAVAKLPTI) && ask.beside("यच्च", "यत्र")
}
