package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.49 सप्तम्यां चोपपीडरुधकर्षः: पार्श्वोपपीडं शेते, व्रजोपरोधं गाः स्थापयति, पाण्युपकर्षं धानाः संगृह्णाति. */
object SaptamyamCopapidaSutra : KrtAffixSutra(
    "3.4.49", "सप्तम्यां चोपपीडरुधकर्षः",
    "सप्तम्यन्त या तृतीयान्त उपपद रहते उप-पूर्वक पीड्, रुध्, कृष् से णमुल् होता है।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("णमुल्"),
) {
    override fun applies(it: KrtAsk) = (it.adhikarana || it.karana) && it.pre == "उप" && it.root("पीड्", "रुध्", "कृष्")
}
