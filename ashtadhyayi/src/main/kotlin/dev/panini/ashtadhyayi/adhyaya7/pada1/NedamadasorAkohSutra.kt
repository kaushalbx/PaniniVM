package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.11: इदम् and अदस् without क keep भिस्: एभिः, अमीभिः; but इमकैः, अमुकैः.
 */
object NedamadasorAkohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.11",
    text = "नेदमदसोरकोः",
    hindiExplanation = "ककाररहित इदम् और अदस् के बाद भिस् को ऐस् नहीं होता: एभिः, अमीभिः।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710011,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** [stem] is इदम् or अदस् without the क of अकच्. */
    fun forbids(stem: DerivationTerm) = stem.upadesha in setOf("इदम्", "अदस्") && Vyanjana.KA !in stem.varnas

    private fun pair(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
        val stem = context.terms.getOrNull(context.terms.lastIndex - 1)?.takeIf { it.kind == TermKind.PRATIPADIKA && forbids(it) } ?: return null
        return (stem to context.terms.last()).takeIf { (_, affix) -> affix.sourceSupAffix == SupAffix.BHIS && !context.isBlockedAtBoundary("7.1.9", stem.id, affix.id) }
    }

    override fun matches(context: DerivationState) = pair(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, affix) = requireNotNull(pair(context))
        return DerivationChange(context.blockAtBoundary("7.1.9", stem.id, affix.id, sutra), "7.1.11 keeps भिस् after ${stem.upadesha}: 7.1.9 does not give ऐस्.")
    }
}
