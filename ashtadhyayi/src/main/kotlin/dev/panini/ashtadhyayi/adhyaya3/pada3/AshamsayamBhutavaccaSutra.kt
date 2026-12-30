package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.132 आशंसायां भूतवच्च: उपाध्यायश्चेदागमत्, आगच्छति, आगमिष्यति, एते व्याकरणमध्यगीष्महि, अधीमहे, अध्येष्यामहे. As for the past in general, so not लङ् or लिट्. */
object AshamsayamBhutavaccaSutra : LakaraSutra(
    "3.3.132", "आशंसायां भूतवच्च",
    "आशंसा में भविष्यत् में भूत और वर्तमान जैसे प्रत्यय विकल्प से होते हैं।",
    setOf(Lakara.LUNG, Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.ASHAMSA)
}
