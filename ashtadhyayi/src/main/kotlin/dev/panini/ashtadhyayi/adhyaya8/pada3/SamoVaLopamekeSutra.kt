package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.term
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * Mahābhāṣya on 8.3.5, समो वा लोपमेके: in some teachers' view the स् that सम्'s रु became before सुट् is optionally
 * dropped, so beside संस्स्करोति and सँस्स्करोति stand संस्करोति and सँस्करोति.
 */
object SamoVaLopamekeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.5-bh1",
    text = "समो वा लोपमेके",
    hindiExplanation = "कुछ आचार्यों के मत में सुट् परे सम् के रु से बने सकार का विकल्प से लोप होता है (भाष्य)।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = true,
    kramaValue = 830034,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = state.terms.dropLast(1).firstOrNull { term ->
        term.varnas.lastOrNull() == Vyanjana.SA &&
            state.substitutions.any { it.targetId == term.id && it.sutra == "8.3.5" } &&
            state.substitutions.any { it.targetId == term.id && it.sutra == "8.3.5-v1" }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(term.id, term.varnas.lastIndex, 1, sutra),
            "समो वा लोपमेके drops the स् of ${term.surface} before सुट्.")
    }
}
