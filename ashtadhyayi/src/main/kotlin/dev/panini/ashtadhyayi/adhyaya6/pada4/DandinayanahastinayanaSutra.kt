package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.174 दाण्डिनायनहास्तिनायनाथर्वणिकजैह्माशिनेयवासिनायनिभ्रौणहत्यधैवत्यसारवैक्ष्वाकमैत्रेयहिरण्मयानि: ऐक्ष्वाक, हिरण्मय: the उ of इक्ष्वाकु, and the य of हिरण्य before मयट्, are lost ready-made; the others keep their final (दाण्डिनायन, हास्तिनायन, आथर्वणिक, जैह्माशिनेय, वासिनायनि), take त् (भ्रौणहत्य, धैवत्य) or lose a syllable (सारव, मैत्रेय). */
object DandinayanahastinayanaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.174", text = "दाण्डिनायनहास्तिनायनाथर्वणिकजैह्माशिनेयवासिनायनिभ्रौणहत्यधैवत्यसारवैक्ष्वाकमैत्रेयहिरण्मयानि",
    hindiExplanation = "दाण्डिनायन आदि निपातन से सिद्ध होते हैं; इक्ष्वाकु के उ का लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640174,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, blocks = setOf("6.4.146", "7.3.2"),
), DerivationSutra {
    private fun target(state: DerivationState) = state.taddhitaJunction()?.takeIf {
        kept[it.stem.upadesha]?.let { affix -> affix == it.affix.upadesha } == true && !state.forbidden(it, "6.4.144") || it.stem.upadesha in setOf("भ्रूणहन्", "धीवन्") && it.stem.varnas.last() == Vyanjana.NA && it.affix.upadesha == "ष्यञ्" ||
            it.stem.upadesha == "सरयू" && it.stem.varnas.size == 6 && it.affix.upadesha == "अण्" || it.stem.upadesha == "मित्रयु" && it.stem.varnas.last() == Svara.U && it.affix.upadesha == "ढञ्" || it.stem.surface == "इक्ष्वाकु" || it.stem.surface == "ऐक्ष्वाकु" || it.stem.surface == "हिरण्य" && it.affix.upadesha == "मयट्" }

    /** These stay as they are before the affix: दाण्डिनायन, हास्तिनायन, आथर्वणिक, जैह्माशिनेय, वासिनायनि. */
    private val kept = mapOf("दण्डिन्" to "फक्", "हस्तिन्" to "फक्", "अथर्वन्" to "ठक्", "जिह्माशिन्" to "ढक्", "वासिन्" to "फिञ्")

    override fun matches(context: DerivationState) = "6.4.175" !in context.appliedSutras && target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        val stem = at.stem
        if (stem.upadesha in kept) return DerivationChange(context.forbid(at, "6.4.144", sutra), "6.4.174 keeps ${stem.surface} as it is.")
        // भ्रौणहत्य, धैवत्य: त् for the न्. सारव: अय् goes, and 6.4.146 does the rest. मैत्रेय: यु goes.
        if (at.affix.upadesha == "ष्यञ्") return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.TA), sutra), "6.4.174 gives त् for the न् of ${stem.surface}.")
        if (stem.upadesha == "सरयू") return DerivationChange(context.deleteTermVarnas(stem.id, 3, 2, sutra), "6.4.174 drops the अय् of ${stem.surface}.")
        val lost = if (stem.upadesha != "मित्रयु" && at.stem.varnas.last() == Svara.U) 1 else 2
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.varnas.size - lost, lost, sutra), "6.4.174 gives ${at.stem.surface} its ready-made form.")
    }
}
