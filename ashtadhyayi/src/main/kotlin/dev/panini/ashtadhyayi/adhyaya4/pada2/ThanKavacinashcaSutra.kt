package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.41 ठञ् कवचिनश्च: कावचिक. */
object ThanKavacinashcaSutra : TaddhitaAffixSutra(
    "4.2.41", "ठञ् कवचिनश्च",
    "कवचिन् से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कवचिन्")
}
