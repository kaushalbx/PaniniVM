package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.80 प्राचामुपादेरडज्वुचौ च: उपड, उपक, उपिय, उपिल, उपिक, उपेन्द्रदत्तक. */
object PracamupaderadajvucauSutra : TaddhitaAffixSutra(
    "5.3.80", "प्राचामुपादेरडज्वुचौ च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अडच् और वुच् विकल्प से होता है।",
    setOf(DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI), listOf("अडच्", "वुच्"), vibhasha = true, blocks = setOf("5.3.78", "5.3.79"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() > 2 && state.says(DerivationalEnvironment.MANUSHYA_NAMAN) && stem.varnas.take(2) == listOf(dev.panini.shiksha.Svara.U, dev.panini.shiksha.Vyanjana.PA)
}
