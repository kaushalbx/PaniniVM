package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.4.25: भागधेय, रूपधेय, नामधेय. */
object BhagarupanamabhyoDheyahVartika : TaddhitaAffixSutra(
    "vartika:5.4.25:bhaga-rupa-namabhyo-dheyah", "भागरूपनामभ्यो धेयः प्रत्ययो वक्तव्यः",
    "भाग, रूप और नामन् से स्वार्थ में धेय होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("धेय"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("भाग", "रूप", "नामन्")
}
