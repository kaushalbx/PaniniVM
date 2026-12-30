package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.136 भविष्यति मर्यादावचनेऽवरस्मिन्: योऽयमध्वा गन्तव्य आ पाटलिपुत्रात् तस्य यदवरं कौशाम्ब्यास्तत्र द्विरोदनं भोक्ष्यामहे. */
object BhavishyatiMaryadavacaneSutra : LakaraNishedhaSutra(
    "3.3.136", "भविष्यति मर्यादावचनेऽवरस्मिन्",
    "सीमा के इधर के भाग में भविष्यत् में लुट् नहीं होता।",
    setOf(Lakara.LUT),
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.MARYADA_AVARA) && !ask.means(LakaraArtha.KALA_VIBHAGA)
}
