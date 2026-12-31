package dev.panini.ashtadhyayi.vartika.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.1.85: उडुलोमाः, शरलोमाः, the descendants of one उडुलोमन्; of one alone औडुलोमि. */
object LomnopatyeshuBahushuVartika : TaddhitaAffixSutra(
    "vartika:4.1.85:lomno-patyeshu-bahushu", "लोम्नोऽपत्येषु बहुषु",
    "लोमन्-अन्त से बहुत अपत्यों के अर्थ में अ होता है।",
    setOf(DerivationalMeaning.APATYA), listOf("अ"), blocks = setOf("4.1.95", "4.1.96"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.BAHUSHU) && stem.endsWith("लोमन्")
}
