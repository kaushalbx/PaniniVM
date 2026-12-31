package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.core.DhatuGana
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.core.SanadiAffix
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.1.25: सत्यापपाशरूपवीणातूलश्लोकसेनालोमत्वचवर्मवर्णचूर्णचुरादिभ्यो णिच्.
 *
 * Vārttika: `ArthaVedaSatyanamApugVartika`.
 */
object CuradibhyoNicSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.25",
    text = "सत्यापपाशरूपवीणातूलश्लोकसेनालोमत्वचवर्मवर्णचूर्णचुरादिभ्यो णिच्",
    hindiExplanation = "चुरादि-गण के धातुओं से परे स्वार्थ में णिच् प्रत्यय होता है।",
    type = SutraType.APAVADA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310025,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    /** सत्याप to चूर्ण; each verb has the sense the Kāśikā names for it (पाशाद् विमोचने, रूपाद् दर्शने …). अर्थ and वेद come by the vārttika on आपुक्. */
    private val nouns = setOf("सत्य", "अर्थ", "वेद", "पाश", "रूप", "वीणा", "तूल", "श्लोक", "सेना", "लोमन्", "त्वच", "वर्मन्", "वर्ण", "चूर्ण").map { it.toVarnas() }

    private fun noun(context: DerivationState) = context.terms.singleOrNull()?.takeIf {
        it.kind == TermKind.PRATIPADIKA && context.context.requestedMeaning == dev.panini.derivation.DerivationalMeaning.NAMA_KARANA && it.varnas in nouns }

    override fun matches(context: DerivationState): Boolean {
        if (noun(context) != null) return true
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        return dhatu.gana == DhatuGana.CURADI &&
            (context.terms.lastOrNull()?.upadesha in TingAffix.entries.map { it.upadesha } || context.terms.lastOrNull()?.isShitKrt() == true) &&
            context.allEffectiveTerms.none { it.matchesAffix(SanadiAffix.NIC) }
    }

    override fun apply(context: DerivationState): DerivationChange {
        noun(context)?.let { stem ->
            return DerivationChange(context.copy(terms = listOf(stem, DerivationTerm("${stem.id}-kyan", "णिच्", TermKind.PRATYAYA, upadesha = "णिच्", createdBySutra = sutra,
                itProcessingPhase = ItProcessingPhase.RAW_UPADESHA))), "3.1.25 adds णिच् to ${stem.surface}.")
        }
        val nic = DerivationTerm(
            "nic", "णिच्", TermKind.PRATYAYA,
            upadesha = "णिच्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
        )
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(nic),
            explanation = "3.1.25 introduces णिच् after a Curādi root.",
        )
    }
}
