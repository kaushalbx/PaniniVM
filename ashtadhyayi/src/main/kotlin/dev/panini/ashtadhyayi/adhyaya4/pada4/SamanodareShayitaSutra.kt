package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.108 समानोदरे शयित ओ चोदात्तः: समानोदर्य. */
object SamanodareShayitaSutra : TaddhitaAffixSutra(
    "4.4.108", "समानोदरे शयित ओ चोदात्तः",
    "समानोदर से वहाँ सोये हुए के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.SHAYITA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समानोदर")
}
