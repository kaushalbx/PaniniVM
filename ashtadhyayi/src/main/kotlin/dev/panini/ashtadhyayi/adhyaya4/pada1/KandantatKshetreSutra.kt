package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.23 काण्डान्तात् क्षेत्रे: a field two rods long is द्विकाण्डा, but a rope is द्विकाण्डी. */
object KandantatKshetreSutra : StriNishedhaSutra(
    "4.1.23", "काण्डान्तात् क्षेत्रे",
    "क्षेत्र वाच्य हो तो काण्डान्त द्विगु से तद्धितलुक् में ङीप् नहीं होता।",
    forbids = setOf("4.1.21"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.TADDHITA_LUK) && state.says(DerivationalEnvironment.DVIGU) && stem.headIs("काण्ड") && state.says(DerivationalEnvironment.KSHETRA)
}
