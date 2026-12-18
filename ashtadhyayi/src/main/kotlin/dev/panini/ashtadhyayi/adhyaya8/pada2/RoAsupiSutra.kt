package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.2.69 रोऽसुपि: र् (not रुँ) for the n of अहन् when no sup follows. Kāśikā: अहर्ददाति, अहर्भुङ्क्ते; अहरहः, अहर्गणः. */
object RoAsupiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.69",
    text = "रोऽसुपि",
    hindiExplanation = "सुप् परे न होने पर अहन् के नकार के स्थान पर रेफ आदेश होता है (अहर्ददाति)।",
    type = SutraType.APAVADA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820069,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    override fun matches(context: DerivationState) = Ahan.notBeforeSup(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(Ahan.notBeforeSup(context))
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.RA), sutra),
            "8.2.69 substitutes र् for the न् of अहन् with no sup after it.")
    }
}
