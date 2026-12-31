package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.107: नगर, पांसुर, पाण्डुर. */
object NagaPamsuPandubhyahVartika : TaddhitaAffixSutra(
    "vartika:5.2.107:naga-pamsu-pandubhyah", "नगपांसुपाण्डुभ्यश्चेति वक्तव्यम्",
    "नग, पांसु और पाण्डु से मत्वर्थ में र होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("र"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नग", "पांसु", "पाण्डु")
}
