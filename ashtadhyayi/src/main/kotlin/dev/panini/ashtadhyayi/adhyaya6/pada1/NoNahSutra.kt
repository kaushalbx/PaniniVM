package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.65 णो नः: the ण् with which a root is taught is न्: नयति, नमति, नह्यति. */
object NoNahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.65", text = "णो नः",
    hindiExplanation = "धातु के आदि णकार को नकार होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610065,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The first sounds of a root taught as [sounds]. */
    fun said(sounds: List<Varna>): List<Varna> = if (sounds.firstOrNull() == Vyanjana.NNA) listOf(Vyanjana.NA) + sounds.drop(1) else sounds

    /** the Dhātupāṭha, whose entries carry the root as it is said asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.65 acts through the Dhātupāṭha, whose entries carry the root as it is said.")
}
