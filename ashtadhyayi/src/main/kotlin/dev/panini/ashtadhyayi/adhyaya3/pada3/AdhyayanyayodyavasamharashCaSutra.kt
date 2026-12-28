package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.122 अध्यायन्यायोद्यावसंहाराश्च: अध्याय, न्याय, उद्याव. */
object AdhyayanyayodyavasamharashCaSutra : KrtAffixSutra(
    "3.3.122", "अध्यायन्यायोद्यावसंहाराश्च",
    "अध्याय, न्याय, उद्याव, संहार घञन्त निपातन हैं।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("घञ्"), bars = setOf("3.3.118"),
) {
    override fun applies(it: KrtAsk) = it.says(SAMJNA) && (it.id == "02.0041" && it.pre == "अधि" || it.pre == "नि" && it.root("नी", "इ") || it.pre == "उद्" && it.root("यु") || it.pre == "सम्" && it.root("हृ") || it.pre == "आङ्" && it.root("धृ"))
}
