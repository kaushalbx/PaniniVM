package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.1.35 तुह्योस्तातङ्ङाशिष्यन्यतरस्याम्: in a blessing, the लोट् endings तु and हि may be replaced by तातङ्: जीवतात् भवान्,
 * जीवतात् त्वम् beside जीवतु, जीव. Being ङित् it replaces the whole ending (Kāśikā), and it is not पित्, so ब्रूतात् takes
 * no ईट्. The speaker states the blessing; it is never read from the form.
 */
object TuhyostatangAshishyanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.35",
    text = "तुह्योस्तातङ्ङाशिष्यन्यतरस्याम्",
    hindiExplanation = "आशीर्वाद अर्थ में लोट् के तु और हि के स्थान पर विकल्प से तातङ् आदेश होता है: जीवतात्।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 1,
    optional = true,
    kramaValue = 710035,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override val appliesByDefault = false

    override fun matches(context: DerivationState): Boolean {
        val ending = context.terms.lastOrNull() ?: return false
        return context.effectiveContext.rupa.lakara == Lakara.LOT &&
            DerivationalEnvironment.ASHIH in context.effectiveContext.environments &&
            sutra !in context.appliedSutras && !ending.itProcessingPending &&
            // The तु of 3.4.86 stands for the लोट् तिप्; it is taken as soon as the ending is there, before any augment (ब्रूतात्).
            (ending.upadesha == "तिप्" && ending.surface in setOf("ति", "तु") || ending.upadesha == "सिप्" && ending.surface == "हि")
    }

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        val replaced = context.replaceWholeAffix(ending.id, "तात्", sutra, WholeAffixDesignationPolicy.Consume)
        // ङित्, and not पित् like the तिप् it replaces: no guṇa, vṛddhi or ईट् (स्तुतात्, ब्रूतात्).
        val substitute = replaced.terms.first { it.id == ending.id }
        val sthani = substitute.sthaniProps
        val ngit = substitute.copy(
            itMarkers = substitute.itMarkers - ItMarker.P + ItMarker.NGIT,
            sthaniProps = sthani?.copy(itMarkers = sthani.itMarkers - ItMarker.P),
            itMarkerEffects = substitute.itMarkerEffects - ItMarker.P,
        )
        return DerivationChange(replaced.replaceTerm(ending.id, ngit), "7.1.35 replaces ${ending.surface} with तातङ् (तात्) in a blessing.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.1.35 declined: the ending stays.", applied = false))
}
