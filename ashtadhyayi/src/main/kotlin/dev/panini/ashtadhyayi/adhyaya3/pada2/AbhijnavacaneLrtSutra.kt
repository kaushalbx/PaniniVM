package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.112 अभिज्ञावचने लृट्: अभिजानासि देवदत्त कश्मीरेषु वत्स्यामः. */
object AbhijnavacaneLrtSutra : LakaraSutra(
    "3.2.112", "अभिज्ञावचने लृट्",
    "स्मरणवाचक उपपद रहते अनद्यतन भूत में लृट् होता है।",
    setOf(Lakara.LRT),
) {
    override fun applies(ask: LakaraAsk) = ask.kala in setOf(KriyaKala.BHUTA_ANADYATANA, KriyaKala.BHUTA_PAROKSHA) && ask.beside(LakaraUpapada.ABHIJNA)
}
