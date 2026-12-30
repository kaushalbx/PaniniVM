package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.150 चित्रीकरणे च: यच्च तत्रभवान् वृषलं याजयेत्; आश्चर्यमेतत्. */
object CitrikaraneCaSutra : LakaraSutra(
    "3.3.150", "चित्रीकरणे च",
    "आश्चर्य में यच्च, यत्र के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.CITRIKARANA) && ask.beside("यच्च", "यत्र")
}
