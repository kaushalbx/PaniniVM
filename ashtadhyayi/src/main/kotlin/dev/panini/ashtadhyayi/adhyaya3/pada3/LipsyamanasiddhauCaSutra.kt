package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.7 लिप्स्यमानसिद्धौ च: यो भक्तं ददाति स स्वर्गं गच्छति, दास्यति … गमिष्यति. */
object LipsyamanasiddhauCaSutra : LakaraSutra(
    "3.3.7", "लिप्स्यमानसिद्धौ च",
    "इष्ट वस्तु से सिद्धि बताने में भविष्यत् में लट् विकल्प से होता है।",
    setOf(Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.LIPSYAMANA_SIDDHI)
}
