package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.145 शिल्पिनि ष्वुन्: नर्तकः, खनकः, रजकः; नर्तकी. The vārttika keeps it to these three. */
object SilpiniShvunSutra : KrtAffixSutra(
    "3.1.145", "शिल्पिनि ष्वुन्",
    "शिल्पी अर्थ में नृत्, खन्, रञ्ज् से ष्वुन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ष्वुन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.SHILPIN) && it.root("नृत्", "खन्", "रञ्ज्")

    /** The vārttika on 6.4.24 drops the न् in रजक. */
    override fun rootForm(ask: KrtAsk) = if (ask.root("रञ्ज्")) "रज्" else null
}
