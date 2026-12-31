package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.shiksha.*
import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.HasMorphosyntax
import dev.panini.derivation.TermKind
import dev.panini.ganapatha.GanaPatha
import dev.panini.shiksha.Samjna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 4.1.41: षिद्गौरादिभ्यश्च. */
object ShidGauradibhyashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.41",
    text = "षिद्गौरादिभ्यश्च",
    hindiExplanation = "स्त्रीत्व में गौरादि गण के प्रातिपदिकों के बाद ङीष् प्रत्यय होता है।",
    type = SutraType.APAVADA,
    chapter = 4,
    pada = 1,
    optional = false,
    kramaValue = 410041,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.PRATYAYA_SELECTION,
    dependencies = setOf("4.1.3"),
    blocks = setOf("4.1.4"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        HasMorphosyntax(linga = Linga.STRI).matches(context) && !context.namesOtherThan(Samjna.NIS) &&
            "4.1.3" in context.activeAdhikaras &&
            context.terms.any { term ->
                term.kind == TermKind.PRATIPADIKA &&
                    // The gaṇa lists पृथिवी with the affix already on it.
                    term.varnas.lastOrNull() != dev.panini.shiksha.Svara.II &&
                    // A feminine affix goes on the noun, before the sup: the marker of शस् in नावः is not the noun's.
                    context.droppedTerms.none { it.sourceSupAffix != null && it.mergedIntoTermId == term.id } &&
                    context.samjnas.none { it.targetId == term.id && it.samjna == Samjna.SHAT } &&
                    (term.hasEffectiveMarker(ItMarker.SH) ||
                        GanaPatha.isEligibleMember(48, term.surface, term.lexicalUses) ||
                        // The gaṇa lists अनडुही and अनड्वाही with the affix already on them.
                        term.surface == "अनडुह्")
            } &&
            context.allEffectiveTerms.none { it.upadesha == "ङीष्" }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        state = context.addTerm(
            DerivationTerm("ngish-suffix", "ङीष्", TermKind.PRATYAYA, upadesha = "ङीष्", createdBySutra = number, itProcessingPhase = dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA),
        ).copy(stage = DerivationStage.PRATYAYA_SELECTED),
        explanation = "4.1.41 introduces ङीष् after an eligible षित् or गौरादि term.",
    )
}
