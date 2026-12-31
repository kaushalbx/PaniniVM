package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.derivation.matchesAffix
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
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
 * Sūtra 3.1.35 कासप्रत्ययादाममन्त्रे लिटि.
 * Prescribes ām periphrastic affix in Liṭ for kāsa root and derived roots.
 */
object KasPratyayadAmAmantreLitSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.35", text = "कासप्रत्ययादाममन्त्रे लिटि",
    hindiExplanation = "लिट् लकार परे रहते कास् धातु तथा प्रत्ययान्त धातुओं से 'आम्' प्रत्यय होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310035,
    role = SutraRole.Apavada, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        // The आम् stands between the root and लिट्, so लिट् is there first: कासाञ्चक्रे.
        context.effectiveContext.rupa.lakara == Lakara.LIT && context.terms.last().let { it.kind == TermKind.PRATYAYA && !it.matchesAffix(dev.panini.core.SanadiAffix.NIC) } &&
        // A सन् or यङ् stem is doubled and finished first: चिकीर्षाञ्चकार, जागदाञ्चक्रे.
        (context.allEffectiveTerms.any { it.id == "abhyasa" } || with(dev.panini.ashtadhyayi.adhyaya7.pada4.SaniMiMaGhuSutra) { context.withoutAbhyasa() } ||
            context.terms.none { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() }) &&
        (context.allEffectiveTerms.any { it.kind == TermKind.DHATU && (it.sourceDhatuId == "01.0710" || it.sourceDhatuId == null && it.surface == "कास्") } ||
            // कास्यनेकाच इति वक्तव्यम् (vārttika): चकासाञ्चकार, दरिद्राञ्चकार. जागृ has its own option in 3.1.38, and ऊर्णु no आम् at all.
            context.allEffectiveTerms.none { it.id == "abhyasa" } && context.terms.any { it.sourceDhatuId in setOf("02.0068", "02.0069", "04.0056", "05.0034", "05.0035") } ||
            // प्रत्ययात्: a root ending in a sanādi pratyaya (3.1.32), such as णिच्: योजयाञ्चकार.
            context.appliedSutras.any { it in namadhatuRules } || // पुत्रीयाञ्चकार, कण्डूयाञ्चकार
            context.allEffectiveTerms.any { term -> (dev.panini.core.SanadiAffix.entries - dev.panini.core.SanadiAffix.KVIP).any { term.matchesAffix(it) } }) &&
        context.allEffectiveTerms.none { it.upadesha == "आम्" }

    /** What makes a root of a noun, and 3.1.27. */
    private val namadhatuRules = (8..21).mapTo(mutableSetOf("3.1.27")) { "3.1.$it" }

    override fun apply(context: DerivationState): DerivationChange {
        val am = DerivationTerm("am", "आम्", TermKind.PRATYAYA, upadesha = "आम्")
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(am),
            explanation = "3.1.35 prescribes आम् affix in Liṭ.",
        )
    }
}
