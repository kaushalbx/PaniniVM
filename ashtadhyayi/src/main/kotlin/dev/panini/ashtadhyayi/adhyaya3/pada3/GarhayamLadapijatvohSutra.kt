package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.142 गर्हायां लडपिजात्वोः: अपि तत्रभवान् वृषलं याजयति, जातु तत्रभवान् वृषलं याजयति; गर्हामहे. */
object GarhayamLadapijatvohSutra : LakaraSutra(
    "3.3.142", "गर्हायां लडपिजात्वोः",
    "निन्दा में अपि, जातु के योग में सब कालों में लट् होता है।",
    setOf(Lakara.LAT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.GARHA) && ask.beside("अपि", "जातु")
}
