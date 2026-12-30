package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.149 गर्हायां च: यच्च तत्रभवान् वृषलं याजयेत्; गर्हामहे. */
object GarhayamCaSutra : LakaraSutra(
    "3.3.149", "गर्हायां च",
    "निन्दा में यच्च, यत्र के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.GARHA) && ask.beside("यच्च", "यत्र")
}
