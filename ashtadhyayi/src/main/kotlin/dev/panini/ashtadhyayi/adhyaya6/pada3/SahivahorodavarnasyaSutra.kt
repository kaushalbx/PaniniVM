package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.3.112: सहिवहोरोदवर्णस्य. When ढ् is elided (8.3.13), the अ of सह् and वह् becomes ओ instead of the dīrgha of
 * 6.3.111: उवह् + थ → उवोढ, वह् + त → वोढा, and by वर्ण also the आ of vṛddhi: अवोढाम्.
 */
object SahivahorodavarnasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.112",
    text = "सहिवहोरोदवर्णस्य",
    hindiExplanation = "ढ् का लोप होने पर सह् और वह् धातुओं के अवर्ण के स्थान पर ओ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630112,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = setOf("षहँ", "वहँ")

    override fun matches(context: DerivationState): Boolean = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (term, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, index, listOf(Svara.O), sutra),
            "6.3.112 replaces the अ of सह्/वह् with ओ after ढ्-lopa.")
    }

    /** The अ just before the ढ् that 8.3.13 elided, inside the root सह् or वह्. */
    internal fun target(context: DerivationState): Pair<DerivationTerm, Int>? = site(context).takeIf { SadhyaiSadhvaSadhetiNigameSutra.target(context) == null }

    internal fun site(context: DerivationState): Pair<DerivationTerm, Int>? = context.substitutions.asReversed()
        .filter { it.sutra == "8.3.13" && it.replacement.isEmpty() }
        .firstNotNullOfOrNull { deletion ->
            val index = deletion.sourceVarnaIndex ?: return@firstNotNullOfOrNull null
            val term = context.terms.firstOrNull { it.id == deletion.targetId } ?: return@firstNotNullOfOrNull null
            if (term.kind != TermKind.DHATU || index == 0) return@firstNotNullOfOrNull null
            val upadesha = term.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: term.upadesha
            if (upadesha !in roots || term.varnas.getOrNull(index - 1) !in setOf(Svara.A, Svara.AA)) return@firstNotNullOfOrNull null
            term to index - 1
        }
}
