package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.2.120 रूपादाहतप्रशंसयोर्यप्: रूप्य, a stamped coin or a handsome man.
 *
 * Vārttika: `YapprakaraneAnyebhyahVartika`.
 */
object RupadAhataSutra : TaddhitaAffixSutra(
    "5.2.120", "रूपादाहतप्रशंसयोर्यप्",
    "रूप से, ठप्पा लगे हुए या सुन्दर के अर्थ में, यप् होता है।",
    setOf(DerivationalMeaning.AHATA_PRASHAMSA), listOf("यप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("रूप")
}
