package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.67 श्राणामांसौदनाट्टिठन्: श्राणिक, मांसौदनिक. */
object ShranamamsaudanattithanSutra : TaddhitaAffixSutra(
    "4.4.67", "श्राणामांसौदनाट्टिठन्",
    "श्राणा, मांसौदन से वह इसे नियत दिया जाता है के अर्थ में टिठन् होता है।",
    setOf(DerivationalMeaning.DIYATE_NIYUKTAM), listOf("टिठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("श्राणा", "मांसौदन")
}
