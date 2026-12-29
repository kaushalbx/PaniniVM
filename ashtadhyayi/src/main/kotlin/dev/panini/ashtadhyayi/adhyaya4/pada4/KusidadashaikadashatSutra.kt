package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.31 कुसीददशैकादशात् ष्ठन्ष्ठचौ: कुसीदिक, दशैकादशिक. */
object KusidadashaikadashatSutra : TaddhitaAffixSutra(
    "4.4.31", "कुसीददशैकादशात् ष्ठन्ष्ठचौ",
    "कुसीद, दशैकादश से निन्द्य रीति से देने वाले के अर्थ में ष्ठन् होता है।",
    setOf(DerivationalMeaning.PRAYACCHATI_GARHYAM), listOf("ष्ठन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कुसीद", "दशैकादश")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) {
        "दशैकादश" -> "ष्ठच्"
        else -> "ष्ठन्"
    })
}
