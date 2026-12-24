package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.103: किमः कः — क substitutes for किम् before a case affix. */
object KimahKahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.103",
    text = "किमः कः",
    hindiExplanation = "विभक्ति परे किम् के स्थान पर क आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720103,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.terms.size < 2) return false
        val stem = context.terms[context.terms.size - 2]
        val hasSup = context.terms.last().sourceSupAffix != null || context.droppedTerms.any { it.sourceSupAffix != null } ||
            context.terms.last().sourceTaddhitaAffix in dev.panini.core.TaddhitaAffix.PRAGDISIYA
        return hasSup && stem.upadesha == "किम्" &&
            stem.varnas == listOf(Vyanjana.KA, Svara.I, Vyanjana.MA)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        return DerivationChange(
            state = context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size,
                listOf(Vyanjana.KA, Svara.A), mapOf(0 to 0, 1 to 1), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.2.103 substitutes क for किम् before a case affix.",
        )
    }
}
