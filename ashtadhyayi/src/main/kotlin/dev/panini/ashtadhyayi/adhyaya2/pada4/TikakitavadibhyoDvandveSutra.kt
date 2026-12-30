package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vacana
import dev.panini.analysis.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.68 तिककितवादिभ्यो द्वन्द्वे: in the द्वन्द्व of many of two lines the affix of both goes: तैकायनयश्च कैतवायनयश्च तिककितवाः.
 * The names are given as the Kāśikā forms them (तिकादि फिञ्, अत इञ्, नडादि फक्, शिवादि अण्, गर्गादि यञ्).
 */
object TikakitavadibhyoDvandveSutra : SamasaVidhiSutra(
    "2.4.68", "तिककितवादिभ्यो द्वन्द्वे",
    "तिककितव आदि द्वन्द्वों में बहुत्व में गोत्र-प्रत्ययों का लुक् होता है।", setOf(SamasaType.DVANDVA), priority = 50,
) {
    private val pairs = mapOf(
        listOf("तैकायनि", "कैतवायनि") to listOf("तिक", "कितव"),
        listOf("वाङ्खरि", "भाण्डीरथि") to listOf("वङ्खर", "भण्डीरथ"),
        listOf("औपकायन", "लामकायन") to listOf("उपक", "लमक"),
        listOf("पाफकि", "नारकि") to listOf("पफक", "नरक"),
        listOf("बाकनखि", "श्वागुदपरिणद्धि") to listOf("बकनख", "श्वगुदपरिणद्ध"),
        listOf("औब्जि", "काकुभ") to listOf("उब्ज", "ककुभ"),
        listOf("लाङ्कि", "शान्तमुखि") to listOf("लङ्क", "शान्तमुख"),
        listOf("औरसायनि", "लाङ्कटि") to listOf("उरस", "लङ्कट"),
        listOf("भ्राष्टकि", "कापिष्ठलि") to listOf("भ्रष्टक", "कपिष्ठल"),
        listOf("कार्ष्णाजिनि", "कार्ष्णसुन्दरि") to listOf("कृष्णाजिन", "कृष्णसुन्दर"),
        listOf("आग्निवेश्य", "दासेरकि") to listOf("अग्निवेश", "दासेरक"),
    )

    override fun applies(context: SamasaRuleContext) =
        context.padas.map { it.upadesha } in pairs && context.padas.all { it.vacana == Vacana.BAHUVACANA }

    override fun apply(context: SamasaRuleContext) =
        formed(context, pairs.getValue(context.padas.map { it.upadesha }).withIndex().associate { it.index to it.value }, vacana = Vacana.BAHUVACANA)
}
