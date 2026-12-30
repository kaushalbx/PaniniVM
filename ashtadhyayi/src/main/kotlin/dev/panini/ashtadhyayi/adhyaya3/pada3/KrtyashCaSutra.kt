package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.171 कृत्याश्च: भवता खल्ववश्यं कटः कर्तव्यः, करणीयः; भवता शतं दातव्यम्. The णिनि of 3.3.170 stands beside them. */
object KrtyashCaSutra : LakaraSutra(
    "3.3.171", "कृत्याश्च",
    "आवश्यक और ऋण अर्थ में कृत्य भी होते हैं।",
    emptySet(), krts = setOf("तव्यत्", "अनीयर्", "यत्", "ण्यत्", "क्यप्", "णिनिँ"),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.AVASHYAKA)
}
