package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.30: वार्धुषिक, a usurer. */
object VrddherVrdhushibhavahVartika : TaddhitaAffixSutra(
    "vartika:4.4.30:vrddher-vrdhushibhavah", "वृद्धेर्वृधुषिभावो वक्तव्यः",
    "वृद्धि से निन्द्य रीति से देने वाले के अर्थ में ठक् होता है और वृद्धि को वृधुषि आदेश होता है।",
    setOf(DerivationalMeaning.PRAYACCHATI_GARHYAM), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वृद्धि")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "वृधुषि")
}
