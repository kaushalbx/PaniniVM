package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.71 मन्त्रे श्वेतवहोक्थशस्पुरोडाशो ण्विन्: श्वेतवाह्, उक्थशास्, पुरोडाश्. */
object MantreShvetavahaSutra : KrtAffixSutra(
    "3.2.71", "मन्त्रे श्वेतवहोक्थशस्पुरोडाशो ण्विन्",
    "मन्त्र में श्वेतवाह्, उक्थशास्, पुरोडाश् ण्विन् से निपातन हैं।",
    senses = setOf(DerivationalMeaning.KARTR, DerivationalMeaning.KARMAN_ARTHA),
    affixes = listOf("ण्विन्"), bars = setOf("3.2.64"),
) {
    override fun applies(it: KrtAsk) = it.says(MANTRA) && if (it.meaning == DerivationalMeaning.KARTR) it.up("उक्थ") && it.root("शंस्") else it.up("श्वेत") && it.root("वह्") || it.up("पुरस्") && it.root("दाश्")

    override fun readyForm(ask: KrtAsk): String? = when {
        ask.root("वह्") -> "श्वेतवाह्"
        ask.root("शंस्") -> "उक्थशास्"
        else -> "पुरोडाश्"
    }
}
