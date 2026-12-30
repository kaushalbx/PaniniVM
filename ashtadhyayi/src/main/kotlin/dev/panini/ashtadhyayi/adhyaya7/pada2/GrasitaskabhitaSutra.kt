package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.34 ग्रसितस्कभितस्तभितोत्तभितचत्तविकस्ता विशस्तृशंस्तृशास्तृतरुतृतरूतृवरुतृवरूतृवरूत्रीरुज्ज्वलितिक्षरितिक्षमितिवमित्यमितीति च: ग्रसितं वा एतत्सोमस्य (ग्रस्तम्), विष्कभिते, स्तभितम्, चत्ता, विकस्तम्; विशस्ता, शंस्ता, प्रशास्ता; तरुतारम्, तरूतारम्, वरुतारम्, वरूतारम्. The verbs उज्ज्वलिति, क्षरिति, वमिति, अमिति have their इ in place of the अ of शप्. */
object GrasitaskabhitaSutra : NisthaItSutra(
    "7.2.34", "ग्रसितस्कभितस्तभितोत्तभितचत्तविकस्ता विशस्तृशंस्तृशास्तृतरुतृतरूतृवरुतृवरूतृवरूत्रीरुज्ज्वलितिक्षरितिक्षमितिवमित्यमितीति च", "वेद में ग्रसित, स्कभित, स्तभित, चत्त, विशस्तृ, तरुतृ आदि निपातन हैं।",
    listOf(
        ItCase(setOf("01.0717", "09.0009", "09.0007"), CHANDAS, affixes = setOf(KrtAffix.KTA), it = true),
        ItCase(setOf("01.1003"), CHANDAS, affixes = setOf(KrtAffix.KTA)),
        ItCase(setOf("01.0996"), CHANDAS, affixes = setOf(KrtAffix.KTA), upasargas = setOf("वि")),
        ItCase(setOf("01.0828"), CHANDAS, affixes = setOf(KrtAffix.TRC), upasargas = setOf("वि")),
        ItCase(setOf("01.0829", "02.0070"), CHANDAS, affixes = setOf(KrtAffix.TRC)),
        ItCase(setOf("01.1124"), CHANDAS, affixes = setOf(KrtAffix.TRC), form = "तर्", agama = dev.panini.shiksha.Svara.U),
        ItCase(setOf("01.1124"), CHANDAS, affixes = setOf(KrtAffix.TRC), form = "तर्", agama = dev.panini.shiksha.Svara.UU),
        ItCase(setOf("05.0008", "09.0045"), CHANDAS, affixes = setOf(KrtAffix.TRC), form = "वर्", agama = dev.panini.shiksha.Svara.U),
        ItCase(setOf("05.0008", "09.0045"), CHANDAS, affixes = setOf(KrtAffix.TRC), form = "वर्", agama = dev.panini.shiksha.Svara.UU),
    ), optional = true,
) {
    private val verbs = setOf("01.0916", "01.0965", "01.0986", "01.0510", "01.0984", "01.0536")

    private fun shap(context: DerivationState) = context.terms.firstOrNull { it.upadesha == "शप्" && it.varnas == listOf(Svara.A) }?.takeIf {
        sutra !in context.appliedSutras && context.says(CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LAT && context.terms.last().upadesha == "तिप्" &&
            context.terms.first { root -> root.kind == TermKind.DHATU }.sourceDhatuId in verbs }

    override fun matches(context: DerivationState) = shap(context) != null || super.matches(context)

    override fun applyAll(state: DerivationState): List<DerivationChange> = shap(state)?.let { shap ->
        listOf(DerivationChange(state.replaceTermVarna(shap.id, 0, listOf(Svara.I), sutra), "7.2.34 has इ for the अ of शप्."),
            DerivationChange(state, "7.2.34 declined.", applied = false)) } ?: super.applyAll(state)
}
