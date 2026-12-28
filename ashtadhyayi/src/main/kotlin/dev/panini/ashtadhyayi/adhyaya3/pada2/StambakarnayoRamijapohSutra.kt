package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.13 स्तम्बकर्णयो रमिजपोः: स्तम्बेरम, कर्णेजप. */
object StambakarnayoRamijapohSutra : KrtAffixSutra(
    "3.2.13", "स्तम्बकर्णयो रमिजपोः",
    "स्तम्ब रहते रम् से और कर्ण रहते जप् से अच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"),
) {
    override fun applies(it: KrtAsk) = it.sup && (it.up("स्तम्ब") && it.root("रम्") || it.up("कर्ण") && it.root("जप्"))

    // 6.3.14 तत्पुरुषे कृति बहुलम्: the locative stays
    override fun upapadaForm(ask: KrtAsk): String? = ask.upapada + "े"
}
