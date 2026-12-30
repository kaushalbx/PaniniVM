package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.120 वृद्धात् प्राचाम्: आढकजम्बुक, नापितवास्तुक. */
object VrddhatPracamSutra : TaddhitaAffixSutra(
    "4.2.120", "वृद्धात् प्राचाम्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठञ् होता है।",
    TaddhitaArtha.shaishika, listOf("ठञ्"), blocks = setOf("4.2.119", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && stem.varnas.last() in setOf(dev.panini.shiksha.Svara.U, dev.panini.shiksha.Svara.UU) && state.says(DerivationalEnvironment.PRACYA_DESHA)
}
