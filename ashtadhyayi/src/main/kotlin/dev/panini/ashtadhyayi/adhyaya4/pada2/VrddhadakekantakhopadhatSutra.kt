package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.141 वृद्धादकेकान्तखोपधात्: आरीहणकीय, आश्वपथिकीय, कौटिशिखीय. */
object VrddhadakekantakhopadhatSutra : TaddhitaAffixSutra(
    "4.2.141", "वृद्धादकेकान्तखोपधात्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), blocks = setOf("4.2.132", "4.2.110", "4.2.123", "4.2.117", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && state.says(DerivationalEnvironment.DESHA) && (stem.endsWith("अक") || stem.endsWith("इक") || stem.varnas.getOrNull(stem.varnas.size - 2) == dev.panini.shiksha.Vyanjana.KHA)
}
