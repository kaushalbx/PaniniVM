package dev.panini.ashtadhyayi.adhyaya6.pada4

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

/**
 * 6.4.71: luṅ-laṅ-lṛṅkṣvaḍ uḍāttaḥ.
 * Prepends the 'aṭ' augment (अ) to the verbal root when followed by a ṅit lakāra (laṅ, luṅ, lṛṅ).
 */
object LunglanglrngksvaduDattaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.71",
    text = "लुङ्लङ्लृङ्क्ष्वडुदात्तः",
    hindiExplanation = "लुङ्, लङ् और लृङ् परे होने पर अङ्ग को अट् का आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640071,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // यक् gives यज्, वह् and वच् their samprasāraṇa first, so that they are vowel-initial for 6.4.72: ऐज्येताम्, औह्येताम्.
        if (context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LANG && context.terms.any { it.upadesha == "यक्" } && (
                dev.panini.ashtadhyayi.adhyaya6.pada1.VacisvapiyajadinamKitiSutra.matches(context) || dev.panini.ashtadhyayi.adhyaya6.pada1.GrahijyaSamprasaranaSutra.matches(context))) return false
        if ("6.4.73" in context.appliedSutras || awaitsYak(context)) return false
        val noAgamaYet = context.allEffectiveTerms.none { it.id == "at-agama" }
        // The आट् of 6.4.72 may still stand apart from the root (ऐरिरत्), and the abhīya rules do not see each other's work.
        return pastAugmentEnvironment(context) && noAgamaYet && "6.4.72" !in context.appliedSutras
    }

    override fun apply(context: DerivationState): DerivationChange = introducePastAugment(context, "अट्", sutra)
}

/** The लङ् of the passive, whose यक् (3.1.67) has still to come and be stripped of its क्. */
private fun awaitsYak(context: DerivationState): Boolean = context.effectiveContext.rupa.let {
    it.lakara == dev.panini.core.Lakara.LANG && it.prayoga in setOf(dev.panini.core.Prayoga.KARMANI, dev.panini.core.Prayoga.BHAVE) } &&
    context.terms.none { it.upadesha == "यक्" && !it.itProcessingPending }
