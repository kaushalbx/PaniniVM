package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.114 विभाषा साकाङ्क्षे: अभिजानासि देवदत्त कश्मीरेषु वत्स्यामस्तत्र सक्तून् पास्यामः, or अवसाम … अपिबाम; with यद् and without. */
object VibhashaSakankseSutra : LakaraSutra(
    "3.2.114", "विभाषा साकाङ्क्षे",
    "और कुछ कहने की आकाङ्क्षा हो तो स्मरण में लृट् विकल्प से होता है।",
    setOf(Lakara.LRT), vibhasha = true, bars = setOf("3.2.112"),
) {
    override fun applies(ask: LakaraAsk) = ask.kala in setOf(KriyaKala.BHUTA_ANADYATANA, KriyaKala.BHUTA_PAROKSHA) && ask.beside(LakaraUpapada.ABHIJNA) && ask.means(LakaraArtha.SAKANKSHA)
}
