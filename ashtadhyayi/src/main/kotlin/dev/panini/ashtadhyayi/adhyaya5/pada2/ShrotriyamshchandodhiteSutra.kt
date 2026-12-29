package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.84 श्रोत्रियंश्छन्दोऽधीते: श्रोत्रिय, else छान्दस. */
object ShrotriyamshchandodhiteSutra : TaddhitaAffixSutra(
    "5.2.84", "श्रोत्रियंश्छन्दोऽधीते",
    "छन्दस् से उसे पढ़ने वाले के अर्थ में श्रोत्रिय विकल्प से निपातित है।",
    setOf(DerivationalMeaning.ADHYAYANA_VEDANA), listOf("घन्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("छन्दस्")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "श्रोत्र")
}
