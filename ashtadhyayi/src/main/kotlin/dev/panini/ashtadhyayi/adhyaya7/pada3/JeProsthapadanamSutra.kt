package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.18 जे प्रोष्ठपदानाम्: प्रोष्ठपादो माणवकः, भद्रपादः; elsewhere प्रौष्ठपदः. */
object JeProsthapadanamSutra : UttarapadaVrddhiSutra(
    "7.3.18", "जे प्रोष्ठपदानाम्",
    "जात अर्थ में प्रोष्ठपद के उत्तरपद के आदि अच् को वृद्धि होती है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = after(stem, listOf("प्रोष्ठ", "भद्र"))?.takeIf { later(stem, listOf("पदा", "पद")) == it && state.context.requestedMeaning == DerivationalMeaning.JATA }?.let { MemberVrddhi(it, *LATER) }
}
