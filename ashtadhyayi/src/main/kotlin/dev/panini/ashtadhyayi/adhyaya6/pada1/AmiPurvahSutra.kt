package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.hasCurrentAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object AmiPurvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.107",
    text = "अमि पूर्वः",
    hindiExplanation = "अम् प्रत्यय के अच् के स्थान पर पूर्ववर्ण रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610107,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    blocks = setOf("6.1.77", "6.1.87", "6.1.101", "6.1.102"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.stage in setOf(DerivationStage.PRATYAYA_SELECTED, DerivationStage.IT_PROCESSED,
            DerivationStage.ANGAKARYA, DerivationStage.PADA_FORMED) &&
            context.terms.getOrNull(context.terms.size - 2)?.varnas?.lastOrNull().let { it is Svara && it !in setOf(Svara.E, Svara.AI, Svara.O, Svara.AU) } && // अकः (from 6.1.101): नावम्
            context.terms.lastOrNull()?.let {
                it.hasCurrentAffix(SupAffix.AM) && it.itProcessingPhase == ItProcessingPhase.PROCESSED &&
                    it.varnas == listOf(Svara.A, Vyanjana.MA)
            } == true

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        val composed = context.deleteTermVarnas(affix.id, 0, 1, sutra)
            .concatenateAfterInitialVowelCoalescence(stem.id, affix, sutra)
        return DerivationChange(
            composed.copy(stage = DerivationStage.FINAL),
            "6.1.107 retains the preceding vowel before अम्."
        )
    }
}
