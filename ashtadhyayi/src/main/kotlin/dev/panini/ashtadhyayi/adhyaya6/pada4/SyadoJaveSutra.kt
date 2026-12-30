package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.28 स्यदो जवे: गोस्यदः, अश्वस्यदः; elsewhere तैलस्यन्दः. */
object SyadoJaveSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.28", text = "स्यदो जवे",
    hindiExplanation = "वेग अर्थ में घञ् परे स्यद निपातन होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640028,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.116"),
), DerivationSutra {
    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && affix.upadesha == "घञ्" && root.varnas == "स्यन्द्".toVarnas() }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null && context.says(DerivationalEnvironment.JAVA)

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(requireNotNull(site(context)).first.id, 3, 1, sutra), "6.4.28 drops the न् of स्यन्द् for speed, with no vṛddhi.")
}
