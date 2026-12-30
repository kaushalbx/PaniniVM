package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.154 सम्भावनेऽलमिति चेत् सिद्धाप्रयोगे: अपि पर्वतं शिरसा भिन्द्यात्, अपि द्रोणपाकं भुञ्जीत; but with अलम् said, अलं देवदत्तो हस्तिनं हनिष्यति. */
object SambhavaneLamSutra : LakaraSutra(
    "3.3.154", "सम्भावनेऽलमिति चेत् सिद्धाप्रयोगे",
    "पूर्ण सामर्थ्य की सम्भावना में, अलम् का प्रयोग न हो तो, लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.SAMBHAVANA) && !ask.beside("अलम्")
}
