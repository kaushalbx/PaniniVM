package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.105 देशे लुबिलचौ च: सिकतिल, सैकत, सिकतावत्, सिकता, शर्करिल, शार्कर. */
object DesheLubilacauCaSutra : TaddhitaAffixSutra(
    "5.2.105", "देशे लुबिलचौ च",
    "सिकता, शर्करा से सूत्र के अर्थ में इलच् और अण् और मतुप् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इलच्", "अण्", "मतुँप्"), blocks = setOf("5.2.104"), lukToo = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सिकता", "शर्करा") && state.says(DerivationalEnvironment.DESHA)

    override fun loses(affix: DerivationTerm) = affix.upadesha == "मतुँप्"
}
