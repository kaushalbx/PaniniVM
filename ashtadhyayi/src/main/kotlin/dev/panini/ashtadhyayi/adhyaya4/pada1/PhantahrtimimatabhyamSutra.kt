package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.150 फाण्टाहृतिमिमताभ्यां णफिञौ: फाण्टाहृत, फाण्टाहृतायनि, मैमत, मैमतायनि. */
object PhantahrtimimatabhyamSutra : TaddhitaAffixSutra(
    "4.1.150", "फाण्टाहृतिमिमताभ्यां णफिञौ",
    "फाण्टाहृति, मिमत से सूत्र के अर्थ में ण और फिञ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ण", "फिञ्"), blocks = setOf("4.1.95", "4.1.101", "4.1.99"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("फाण्टाहृति", "मिमत") && state.says(DerivationalEnvironment.SAUVIRA)
}
