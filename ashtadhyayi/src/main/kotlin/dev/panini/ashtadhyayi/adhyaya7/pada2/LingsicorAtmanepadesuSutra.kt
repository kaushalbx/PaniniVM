package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.TingAffix
import dev.panini.core.PadaType
import dev.panini.shiksha.Vyanjana

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.42: लिङ्सिचोरात्मनेपदेषु. */
object LingsicorAtmanepadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.42", text = "लिङ्सिचोरात्मनेपदेषु",
    hindiExplanation = "आत्मनेपद में लिङ् और सिच् प्रत्ययों से पहले विकल्प से इट् आगम होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = true, kramaValue = 720042,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun sicIndex(context: DerivationState): Int = context.terms.indexOfFirst {
        it.upadesha == "सिँच्" && it.varnas == listOf(Vyanjana.SA)
    }

    override fun matches(context: DerivationState): Boolean {
        val ending = context.terms.lastOrNull() ?: return false
        val isAtmanepada = TingAffix.entries.any { it.pada == PadaType.ATMANEPADA && it.upadesha == ending.upadesha }
        if (!isAtmanepada) return false
        val sicIndex = sicIndex(context)
        // The anuvṛtti of 7.2.38 वॄतो वा limits this to वृङ्, वृञ् and the ॠ-final roots: अवरिष्ट / अवृत, अतरिष्ट / अतीर्ष्ट.
        if (sicIndex <= 0) return false
        val dhatu = context.terms.subList(0, sicIndex).lastOrNull { it.kind == TermKind.DHATU } ?: return false
        val upadesha = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: dhatu.upadesha
        if (upadesha !in setOf("वृङ्", "वृञ्") && dhatu.varnas.lastOrNull() != dev.panini.shiksha.Svara.RR) return false
        return sicIndex > 0 && context.allEffectiveTerms.none { it.id == "it-agama" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sicIndex = sicIndex(context)
        val sic = context.terms[sicIndex]
        val itAgama = DerivationTerm(
            "it-agama", "इट्", TermKind.AGAMA,
            upadesha = "इट्",
            createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = sic.id,
            mergeIntoAugmentTarget = false,
        )
        return DerivationChange(
            context.copy(
                terms = context.terms.take(sicIndex) + itAgama + context.terms.drop(sicIndex),
                stage = DerivationStage.IT_PROCESSED,
            ),
            "7.2.42 optionally inserts इट् before सिच् in the Atmanepada.",
        )
    }
}
