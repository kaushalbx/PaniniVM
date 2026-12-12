package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.Lakara
import dev.panini.core.SanadiAffix
import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.sutra.*

/** 7.2.70 ऋद्धनोः स्ये: a root in short ऋ, and हन्, take इट् before स्य: करिष्यति, मरिष्यति, हनिष्यति. */
object RddhanohSyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.70", text = "ऋद्धनोः स्ये",
    hindiExplanation = "ह्रस्व ऋकारान्त धातु तथा हन् से परे 'स्य' को इट् आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720070,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara !in setOf(Lakara.LRT, Lakara.LRNG)) return false
        val sya = context.terms.indexOfFirst { it.upadesha == "स्य" }
        val root = context.terms.getOrNull(sya - 1)?.takeIf { it.kind == TermKind.DHATU } ?: return false
        if (context.allEffectiveTerms.any { it.id == "it-agama" || it.matchesAffix(SanadiAffix.NIC) }) return false
        // The root as taught: 7.3.84 may already have given it guṇa.
        val taught = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }
        return (taught?.sourceVarnas ?: root.varnas).lastOrNull() == Svara.R || (taught?.upadesha ?: root.upadesha) == "हनँ"
    }

    override fun apply(context: DerivationState): DerivationChange {
        val sya = context.terms.indexOfFirst { it.upadesha == "स्य" }
        val it = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = context.terms[sya].id,
            mergeIntoAugmentTarget = false)
        return DerivationChange(
            context.copy(terms = context.terms.take(sya) + it + context.terms.drop(sya),
                stage = maxOf(context.stage, DerivationStage.IT_PROCESSED)),
            "7.2.70 gives स्य its इट् after a root in ऋ or हन्.",
        )
    }
}
