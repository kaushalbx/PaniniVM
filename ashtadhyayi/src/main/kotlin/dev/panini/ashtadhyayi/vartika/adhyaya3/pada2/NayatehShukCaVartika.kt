package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.135: नेष्टृ, a priest. */
object NayatehShukCaVartika : KrtAffixSutra(
    "vartika:3.2.135:nayateh-shuk-ca", "नयतेः षुक् च",
    "ऋत्विज् के नाम में नी से तृन् होता है और षुक् आगम होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("तृन्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.root("नी") && it.pres.isEmpty() && it.upapada == null

    override fun rootForm(ask: KrtAsk): String? = "नेष्"
}
