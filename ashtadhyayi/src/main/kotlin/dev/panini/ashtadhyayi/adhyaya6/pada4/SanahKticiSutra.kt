package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.45 सनः क्तिचि लोपश्चास्यान्यतरस्याम्: सातिः, सन्तिः, सतिः. */
object SanahKticiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.45", text = "सनः क्तिचि लोपश्चास्यान्यतरस्याम्",
    hindiExplanation = "क्तिच् परे सन् के न् को आ होता है, और विकल्प से लोप।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640045,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.42", "6.4.37"),
), DerivationSutra {
    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.sourceDhatuId in setOf("08.0002", "01.0535") && root.varnas.size == 3 && affix.upadesha == "क्तिच्" }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> = requireNotNull(site(state)).first.let { root -> listOf(
        DerivationChange(state.replaceTermVarnaRange(root.id, 1, 2, listOf(Svara.AA), emptyMap(), sutra), "6.4.45 puts आ for the न् of सन्."),
        DerivationChange(state.deleteTermVarnas(root.id, 2, 1, sutra), "6.4.45 drops the न् of सन्."),
        DerivationChange(state.retaining(sutra), "6.4.45: सन् stays as it is.")) }
}
