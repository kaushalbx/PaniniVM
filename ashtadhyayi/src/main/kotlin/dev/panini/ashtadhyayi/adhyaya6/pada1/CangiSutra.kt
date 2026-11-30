package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.11 चङि (with 6.1.1 एकाचो द्वे प्रथमस्य): before चङ् the root is reduplicated; the abhyāsa rules 7.4.59–7.4.66
 * and 8.4.54 then reduce the copy: अचीकरत्, अशिश्रियत्, अदुद्रुवत्. In a ṇyanta root the copy is taken after 7.4.1.
 */
object CangiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.11", text = "चङि",
    hindiExplanation = "चङ् परे होने पर अनभ्यास धातु का द्वित्व होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610011,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.terms.any { it.upadesha == "चङ्" && it.itDesignations.isEmpty() } &&
            context.terms.any { it.kind == TermKind.DHATU } &&
            context.terms.none { it.id == "abhyasa" } &&
            !dev.panini.ashtadhyayi.adhyaya7.pada4.NauCangyUpadhayaHrasvahSutra.matches(context)

    override fun apply(context: DerivationState): DerivationChange {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        val dhatu = context.terms[index]
        val abhyasa = DerivationTerm("abhyasa", dhatu.surface, TermKind.DHATU, upadesha = dhatu.upadesha)
        return DerivationChange(
            context.copy(terms = context.terms.take(index) + abhyasa + context.terms.drop(index),
                stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "6.1.11 reduplicates ${dhatu.surface} before चङ्.",
        )
    }
}
