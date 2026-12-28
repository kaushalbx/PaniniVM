package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.37 उग्रम्पश्येरम्मदपाणिन्धमाश्च: उग्रम्पश्य, पाणिन्धम, इरम्मद without its श्यन्. */
object UgrampashyeraPanindhamaSutra : KrtAffixSutra(
    "3.2.37", "उग्रम्पश्येरम्मदपाणिन्धमाश्च",
    "उग्रम्पश्य और पाणिन्धम खश् से निपातन हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खश्"), bars = setOf("3.2.3"),
) {
    override fun applies(it: KrtAsk) = it.up("उग्र") && it.root("दृश्") || it.up("पाणि") && it.root("ध्मा") || it.up("इरा") && it.root("मद्")

    override fun readyForm(ask: KrtAsk): String? = if (ask.root("मद्")) "इरम्मद" else null
}
