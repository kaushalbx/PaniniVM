package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 6.1.12: चक्र, चिक्लिद. */
object KrnadinamKeVartika : KrtAffixSutra(
    "vartika:6.1.12:krnadinam-ke", "कृञादीनां के द्वे भवत इति वक्तव्यम्",
    "क होने पर कृ और क्लिद् को द्वित्व होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("क"), bars = setOf("3.3.121"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && (it.upadesha == "डुकृञ्" || it.root("क्लिद्"))

    override fun rootForm(ask: KrtAsk): String? = if (ask.root("क्लिद्")) "चिक्लिद्" else "चकृ"
}
