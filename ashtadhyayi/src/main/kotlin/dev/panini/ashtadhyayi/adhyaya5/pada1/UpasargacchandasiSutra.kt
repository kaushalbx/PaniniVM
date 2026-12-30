package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.118 उपसर्गाच्छन्दसि धात्वर्थे: उद्वत्, निवत्. */
object UpasargacchandasiSutra : TaddhitaAffixSutra(
    "5.1.118", "उपसर्गाच्छन्दसि धात्वर्थे",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वति होता है।",
    setOf(DerivationalMeaning.DHATVARTHA), listOf("वतिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = dev.panini.core.Upasarga.entries.any { it.upadesha == stem.surface } && state.says(DerivationalEnvironment.CHANDAS)
}
