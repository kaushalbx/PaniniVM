package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.4.71: तस्मान्नुड् द्विहलः. */
object TasmanNudDvihalahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.71", text = "तस्मान्नुड् द्विहलः",
    hindiExplanation = "लिट् में दीर्घ हुए अकारवाले अभ्यास के बाद दो हलों वाले धातु से पहले नुट् का आगम होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740071,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val abhyasaIndex = context.terms.indexOfFirst { it.id == "abhyasa" }
        val dhatu = context.terms.drop(abhyasaIndex + 1).firstOrNull { it.kind == TermKind.DHATU } ?: return false
        // नुट् goes in once लिट् itself stands after the root (3.2.115); before that the root has no लिट् to condition it.
        return context.effectiveContext.rupa.lakara == Lakara.LIT && context.terms.any { it.kind == TermKind.PRATYAYA } &&
            abhyasaIndex >= 0 && context.terms[abhyasaIndex].varnas.firstOrNull() == Svara.AA &&
            // The र् that is part of ऋ counts as a हल् (Kāśikā): आनृधतुः. So does an anusvāra, the root's न्: आनंहे.
            dhatu.varnas.count { it !is Svara } + (if (Svara.R in dhatu.varnas) 1 else 0) >= 2 && context.terms.none { it.id == "nut" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasaIndex = context.terms.indexOfFirst { it.id == "abhyasa" }
        val dhatu = context.terms.drop(abhyasaIndex + 1).first { it.kind == TermKind.DHATU }
        val nut = DerivationTerm(
            "nut", "नुँट्", TermKind.AGAMA,
            upadesha = "नुँट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            augmentTargetId = dhatu.id, mergeIntoAugmentTarget = false,
        )
        return DerivationChange(
            context.copy(terms = context.terms.take(abhyasaIndex + 1) + nut + context.terms.drop(abhyasaIndex + 1)),
            "7.4.71 introduces raw नुँट् after the lengthened abhyāsa, targeted at the beginning of the root.",
        )
    }
}
