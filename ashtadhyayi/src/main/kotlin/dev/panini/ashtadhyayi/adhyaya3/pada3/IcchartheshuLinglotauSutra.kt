package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.157 इच्छार्थेषु लिङ्लोटौ: इच्छामि भुञ्जीत भवान्, भुङ्क्तां भवान्. */
object IcchartheshuLinglotauSutra : LakaraSutra(
    "3.3.157", "इच्छार्थेषु लिङ्लोटौ",
    "इच्छार्थक धातु के योग में लिङ् और लोट् होते हैं।",
    setOf(Lakara.LING, Lakara.LOT),
) {
    override fun applies(ask: LakaraAsk) = ask.beside(LakaraUpapada.ICCHARTHA) && ask.means(LakaraArtha.KAMA_PRAVEDANA)
}
