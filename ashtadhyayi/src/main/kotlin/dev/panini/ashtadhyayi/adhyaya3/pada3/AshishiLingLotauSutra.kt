package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.3.173 आशिषि लिङ्लोटौ: लिङ् (and लोट्) in the sense of a blessing. Its tiṅ are ārdhadhātuka by 3.4.116, so
 * no vikaraṇa follows the root: भूयात्, एधिषीष्ट.
 */
object AshishiLingLotauSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.3.173", text = "आशिषि लिङ्लोटौ",
    hindiExplanation = "आशीर्वाद के अर्थ में लिङ् और लोट् होते हैं।",
    type = SutraType.NITYA, chapter = 3, pada = 3, optional = false, kramaValue = 330173,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.effectiveContext.isAshirling && context.stage == DerivationStage.INITIAL

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.addTerm(DerivationTerm("ling", "लिङ्", TermKind.PRATYAYA, upadesha = "लिङ्"))
            .copy(stage = DerivationStage.PRATYAYA_SELECTED),
        "3.3.173 selects लिङ् in the sense of a blessing.",
    )
}
