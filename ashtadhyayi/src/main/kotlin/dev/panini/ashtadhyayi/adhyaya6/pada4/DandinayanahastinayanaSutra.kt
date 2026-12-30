package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.174 दाण्डिनायनहास्तिनायनाथर्वणिकजैह्माशिनेयवासिनायनिभ्रौणहत्यधैवत्यसारवैक्ष्वाकमैत्रेयहिरण्मयानि: ऐक्ष्वाक, हिरण्मय: the उ of इक्ष्वाकु, and the य of हिरण्य before मयट्, are lost ready-made. The other words of the list are not made here. */
object DandinayanahastinayanaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.174", text = "दाण्डिनायनहास्तिनायनाथर्वणिकजैह्माशिनेयवासिनायनिभ्रौणहत्यधैवत्यसारवैक्ष्वाकमैत्रेयहिरण्मयानि",
    hindiExplanation = "दाण्डिनायन आदि निपातन से सिद्ध होते हैं; इक्ष्वाकु के उ का लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640174,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, blocks = setOf("6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState) = state.taddhitaJunction()?.takeIf {
        it.stem.surface == "इक्ष्वाकु" || it.stem.surface == "ऐक्ष्वाकु" || it.stem.surface == "हिरण्य" && it.affix.upadesha == "मयट्" }

    override fun matches(context: DerivationState) = "6.4.175" !in context.appliedSutras && target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        val lost = if (at.stem.varnas.last() == Svara.U) 1 else 2
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.varnas.size - lost, lost, sutra), "6.4.174 gives ${at.stem.surface} its ready-made form.")
    }
}
