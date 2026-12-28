package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.109 उपेयिवाननाश्वाननूचानश्च: उपेयिवस् (and समीयिवस्, ईयिवस्), अनाश्वस्, अनूचान. */
object UpeyivanAnashvanSutra : KrtAffixSutra(
    "3.2.109", "उपेयिवाननाश्वाननूचानश्च",
    "उपेयिवस्, अनाश्वस्, अनूचान निपातन हैं।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्वसुँ", "कानच्"),
) {
    override fun applies(it: KrtAsk) = it.root("इ") && it.upapada == null && (it.pres.isEmpty() || it.pre in setOf("उप", "सम्")) || it.up("नञ्") && it.root("अश्") || it.pre == "अनु" && it.root("वच्")

    override fun readyForm(ask: KrtAsk): String? = when {
        ask.root("अश्") -> "अनाश्वस्"
        ask.root("वच्") -> "अनूचान"
        ask.pres.isEmpty() -> "ईयिवस्"
        ask.pre == "उप" -> "उपेयिवस्"
        ask.pre == "सम्" -> "समीयिवस्"
        else -> null
    }
}
