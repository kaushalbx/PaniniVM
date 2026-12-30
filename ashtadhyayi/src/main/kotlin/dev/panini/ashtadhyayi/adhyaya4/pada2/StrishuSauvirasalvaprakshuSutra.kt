package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.76 स्त्रीषु सौवीरसाल्वप्राक्षु: दात्तामित्र, काकन्द, वैधूमाग्न. */
object StrishuSauvirasalvaprakshuSutra : TaddhitaAffixSutra(
    "4.2.76", "स्त्रीषु सौवीरसाल्वप्राक्षु",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अञ् होता है।",
    TaddhitaArtha.caturartha, listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.STRI_DESHA)
}
