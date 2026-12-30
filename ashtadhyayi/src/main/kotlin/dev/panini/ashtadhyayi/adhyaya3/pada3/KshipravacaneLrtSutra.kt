package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.133 क्षिप्रवचने लृट्: उपाध्यायश्चेत् क्षिप्रमागमिष्यति क्षिप्रं व्याकरणमध्येष्यामहे. */
object KshipravacaneLrtSutra : LakaraSutra(
    "3.3.133", "क्षिप्रवचने लृट्",
    "शीघ्रवाचक शब्द के योग में आशंसा में लृट् होता है।",
    setOf(Lakara.LRT),
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.ASHAMSA) && ask.beside(LakaraUpapada.KSHIPRA)
}
