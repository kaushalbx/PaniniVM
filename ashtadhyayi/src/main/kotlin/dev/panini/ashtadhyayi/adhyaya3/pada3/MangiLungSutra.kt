package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.175 माङि लुङ्: मा कार्षीत्, मा हार्षीत्. */
object MangiLungSutra : LakaraSutra(
    "3.3.175", "माङि लुङ्",
    "माङ् के योग में लुङ् होता है।",
    setOf(Lakara.LUNG),
) {
    override fun applies(ask: LakaraAsk) = ask.beside("माङ्") && !ask.beside("स्म")
}
