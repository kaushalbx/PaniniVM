package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.155 विभाषा धातौ सम्भावनवचनेऽयदि: सम्भावयामि भुञ्जीत भवान्, भोक्ष्यते भवान्; but with यद् always सम्भावयामि यद् भुञ्जीत भवान्. */
object VibhashaDhatauSambhavanavacaneSutra : LakaraSutra(
    "3.3.155", "विभाषा धातौ सम्भावनवचनेऽयदि",
    "सम्भावनावाचक धातु के योग में, यद् न हो तो, लिङ् विकल्प से होता है।",
    setOf(Lakara.LING), vibhasha = true, bars = setOf("3.3.154"),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.SAMBHAVANA) && ask.beside(LakaraUpapada.SAMBHAVANA_VACANA) && !ask.beside("यद्", "अलम्")
}
