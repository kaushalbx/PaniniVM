package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.73 दाशगोघ्नौ संप्रदाने: दाशन्ति तस्मै दाशः; आगताय तस्मै गां दातुं हन्तीति गोघ्नोऽतिथिः. */
object DashagoghnauSampradaneSutra : KrtAffixSutra(
    "3.4.73", "दाशगोघ्नौ संप्रदाने",
    "संप्रदान में दाश और गोघ्न निपातित हैं।",
    senses = setOf(DerivationalMeaning.SAMPRADANA_ARTHA),
    affixes = listOf("अच्", "टक्"),
) {
    override fun applies(it: KrtAsk) = it.root("दाश्") && it.upapada == null || it.root("हन्") && it.up("गो")
    override fun readyForm(ask: KrtAsk) = if (ask.root("दाश्")) "दाश" else "गोघ्न"
}
