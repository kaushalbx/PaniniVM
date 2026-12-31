package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.140: in the Veda यत् after वसु adds no sense: वसव्यैः is वसुभिः. */
object VasushabdadapiYatVartika : TaddhitaAffixSutra(
    "vartika:4.4.140:vasu-shabdad-api", "वसुशब्दादपि यद् वक्तव्यः",
    "वेद में वसु से स्वार्थ में भी यत् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("यत्"), ungoverned = true, blocks = setOf("5.4.38"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("वसु")
}
