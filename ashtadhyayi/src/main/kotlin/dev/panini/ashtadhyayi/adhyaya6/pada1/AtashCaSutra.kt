package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

object AtashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.90", text = "आटश्च", hindiExplanation = "आट् से परे अच् के साथ वृद्धि एकादेश होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610090,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.87", "6.1.88", "6.1.92", "6.1.97", "6.1.101"),
), DerivationSutra {
    /** What doubling leaves in front of the root, when it begins with a vowel. */
    private val doubled = setOf("ajadi", "abhyasa")

    /** ऋ of the जुहोत्यादि gaṇa is doubled, and its abhyāsa is इय् (6.4.78), before the आट् joins it: ऐयः. So is the इ of इङ् before a vowel (6.4.77): अध्यैयत, अध्यैयि. */
    private fun awaitsIyang(context: DerivationState) = context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LANG &&
        context.effectiveContext.requestedSanadi.isEmpty() && (context.terms.any { it.sourceDhatuId == "03.0017" } && "6.4.78" !in context.appliedSutras ||
            context.terms.any { it.sourceDhatuId == "02.0041" } && "6.4.77" !in context.appliedSutras && context.terms.none { it.upadesha == "यक्" } && context.terms.last().varnas.firstOrNull() is Svara)

    private fun target(state: DerivationState): Pair<DerivationTerm, DerivationTerm>? = state.terms.zipWithNext().firstOrNull { (augment, root) ->
        augment.kind == TermKind.AGAMA && augment.upadesha == "आट्" &&
            augment.varnas == listOf(Svara.AA) && augment.itProcessingPhase == ItProcessingPhase.PROCESSED &&
            (augment.augmentTargetId == root.id || root.id in doubled) && !augment.mergeIntoAugmentTarget && "1.1.46" in augment.establishedBySutras &&
            root.varnas.firstOrNull() is Svara &&
            ((augment.createdBySutra == "6.4.72" && (root.kind == TermKind.DHATU || root.id in doubled)) ||
                (augment.createdBySutra == "7.3.112" && root.kind == TermKind.PRATYAYA &&
                    root.hasEffectiveMarker(dev.panini.core.ItMarker.NGIT)))
    }
    override fun matches(context: DerivationState) = !context.awaitsCangDoubling() && !awaitsIyang(context) && target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (augment, root) = requireNotNull(target(context))
        val replacement = requireNotNull(Varnamala.getVrddhi(root.varnas.first() as Svara))
        // Before चङ् the आट् stands before the vowel that 6.1.2 has left in front of the doubled syllable: ऐरिरत्.
        var prepared = if (root.id in doubled) context.replaceTerm(augment.id, augment.copy(augmentTargetId = root.id)) else context
        for (rule in blocks) prepared = prepared.blockAtBoundary(rule, augment.id, root.id, sutra)
        return DerivationChange(prepared.coalescePrecedingAugmentVowel(root.id, augment.id, replacement, sutra)
            .copy(stage = DerivationStage.PADA_FORMED), "6.1.90 coalesces prescribed āṭ with the following vowel as vṛddhi.")
    }
}
