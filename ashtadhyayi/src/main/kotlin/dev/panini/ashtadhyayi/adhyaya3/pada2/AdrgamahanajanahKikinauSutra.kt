package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.171 आदृगमहनजनः किकिनौ लिट् च: पपि, ददि, ततुरि, जगुरि, जघ्नि in the Veda; by the vārttikas everywhere दधि, चक्रि, सस्रि, जज्ञि, जग्मि, नेमि, and from यङ् stems सासहि, चाचलि, पापति. */
object AdrgamahanajanahKikinauSutra : KrtAffixSutra(
    "3.2.171", "आदृगमहनजनः किकिनौ लिट् च",
    "छन्द में आकारान्त, ऋकारान्त, गम्, हन्, जन् से शील अर्थ में कि, किन् होते हैं और वे लिट्-वत् हैं।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("कि"),
) {
    override fun applies(it: KrtAsk) = if (it.sanadi == "यङ्") it.root("सह्", "वह्", "चल्", "पत्") else it.sanadi == null && !it.nic && it.pres.isEmpty() && it.upapada == null &&
        (it.root("धा", "कृ", "सृ", "जन्", "गम्", "नम्") || it.says(CHANDAS) && (it.endsInA || it.endsIn(Svara.R) || it.endsIn(Svara.RR) || it.root("हन्", "सद्")))

    override val takesSanadi get() = true

    /** Of the vārttika’s words कर्तृ and the like stay beside चक्रि. */
    override fun leavesGeneral(ask: KrtAsk) = ask.sanadi == null && !ask.says(DerivationalEnvironment.CHANDAS)
}
