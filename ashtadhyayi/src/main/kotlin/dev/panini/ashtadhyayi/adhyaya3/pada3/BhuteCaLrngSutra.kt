package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.140 भूते च: दृष्टो मया भवत्पुत्रोऽन्नार्थी चङ्क्रम्यमाणः, यदि स तेन दृष्टोऽभविष्यद् अभोक्ष्यत; न तु भुक्तवान्. */
object BhuteCaLrngSutra : LakaraSutra(
    "3.3.140", "भूते च",
    "भूत में भी, लिङ् के निमित्त रहते, क्रिया न होने पर लृङ् होता है।",
    setOf(Lakara.LRNG),
) {
    override fun applies(ask: LakaraAsk) = ask.past && ask.means(LakaraArtha.KRIYATIPATTI)
}
