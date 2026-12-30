package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.24 एतेर्लिङि: इण् after an upasarga stays short before the kit लिङ्, where 7.4.25 would lengthen it: उदियात्, समियात्, अन्वियात्; not after आङ्: एयात्. */
object EterLingiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.24", text = "एतेर्लिङि",
    hindiExplanation = "उपसर्ग से परे इण् को यकारादि कित् लिङ् में ह्रस्व होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740024,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.25"),
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? = if (sutra in context.appliedSutras || !governs(context)) null
        else rootBeforeKitYasut(context)?.takeIf { it.sourceDhatuId == "02.0040" && it.varnas == listOf(Svara.I) }

    fun governs(context: DerivationState) = nearestUpasarga(context).let { it != null && it != "आङ्" && it != "आ" } &&
        context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId == "02.0040" }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { context.retainTermVarna(it.id, 0, Svara.I, sutra) }, "7.4.24 keeps इण् short after an upasarga.")
}
