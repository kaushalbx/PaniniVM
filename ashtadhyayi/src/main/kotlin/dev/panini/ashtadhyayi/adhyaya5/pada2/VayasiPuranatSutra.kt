package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.130 वयसि पूरणात्: पञ्चमिन्, नवमिन्, दशमिन्. */
object VayasiPuranatSutra : TaddhitaAffixSutra(
    "5.2.130", "वयसि पूरणात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.VAYAS) && (stem.isIn("प्रथम", "द्वितीय", "तृतीय", "चतुर्थ", "पञ्चम", "षष्ठ", "सप्तम", "अष्टम", "नवम", "दशम") || stem.madeWith("डट्", "मट्", "तीय"))
}
