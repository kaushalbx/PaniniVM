package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.135: त्वष्टृ, the god. */
object TvisherDevatayamVartika : KrtAffixSutra(
    "vartika:3.2.135:tvisher-devatayam", "त्विषेर्देवतायामकारश्चोपधाया अनिट्त्वं च",
    "देवता के नाम में त्विष् से तृन् होता है और उपधा को अकार होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("तृन्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.root("त्विष्") && it.pres.isEmpty() && it.upapada == null

    override fun rootForm(ask: KrtAsk): String? = "त्वष्"
}
