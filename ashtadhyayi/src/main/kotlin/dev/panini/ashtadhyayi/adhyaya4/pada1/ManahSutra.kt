package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.11 मनः: a stem in मन् has no ङीप्: सीमन्, पामन् (सीमानौ). */
object ManahSutra : StriNishedhaSutra(
    "4.1.11", "मनः",
    "मन्नन्त प्रातिपदिक से ङीप् नहीं होता।",
    forbids = setOf("4.1.5"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.varnas.takeLast(3) == listOf(Vyanjana.MA, Svara.A, Vyanjana.NA)
}
