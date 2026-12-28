package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.177 भ्राजभासधुर्विद्युतोर्जिपॄजुग्रावस्तुवः क्विप्: विभ्राज्, भास्, धुर्, विद्युत्, ऊर्ज्, पुर्, जू, ग्रावस्तुत्. दृशि in the next sūtra lengthens जू (Kāśikā). */
object BhrajabhasaKvipSutra : KrtAffixSutra(
    "3.2.177", "भ्राजभासधुर्विद्युतोर्जिपॄजुग्रावस्तुवः क्विप्",
    "भ्राज् आदि से शील अर्थ में क्विप् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("क्विप्"), bars = setOf("3.2.78"),
) {
    override fun applies(it: KrtAsk) = !it.nic && it.root("भ्राज्", "भास्", "धुर्व्", "द्युत्", "उर्ज्", "पॄ") || it.root("जु") && it.pres.isEmpty() || it.up("ग्रावन्") && it.root("स्तु")

    override fun rootForm(ask: KrtAsk): String? = if (ask.root("जु")) "जू" else if (ask.root("उर्ज्")) "ऊर्ज्" /* 8.2.78 */ else null
}
