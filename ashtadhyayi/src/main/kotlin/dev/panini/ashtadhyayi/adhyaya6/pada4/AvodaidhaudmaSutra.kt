package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.29 अवोदैधौद्मप्रश्रथहिमश्रथाः: the न् of उन्द्, इन्ध् and श्रन्थ् goes, with guṇa in the first three and no vṛddhi in the last two. */
object AvodaidhaudmaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.29", text = "अवोदैधौद्मप्रश्रथहिमश्रथाः",
    hindiExplanation = "अवोद, एध, ओद्म, प्रश्रथ, हिमश्रथ निपातन हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640029,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.116", "7.3.86", "6.4.23", "6.4.24"),
), DerivationSutra {
    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && names(context, root, affix) }

    private fun names(context: DerivationState, root: DerivationTerm, affix: DerivationTerm): Boolean {
        val before = context.effectiveContext.krtWords?.upasargas.orEmpty() + context.terms.filter { it.id == "upasarga_1" }.mapNotNull { it.upadesha }
        return when (affix.upadesha) {
            "घञ्" -> root.varnas == "उन्द्".toVarnas() && before.lastOrNull() == "अव" || root.varnas == "इन्ध्".toVarnas() ||
                root.varnas == "श्रन्थ्".toVarnas() && (before.lastOrNull() == "प्र" || context.effectiveContext.krtWords?.upapada == "हिम")
            "मनिँन्", "मनिन्" -> root.varnas == "उन्द्".toVarnas()
            else -> false
        }
    }

    private fun nipatana(context: DerivationState): DerivationState {
        val root = requireNotNull(site(context)).first
        val given = when (root.varnas.first()) { Svara.U -> "ओद्"; Svara.I -> "एध्"; else -> "श्रथ्" }
        return context.replaceTermVarnaRange(root.id, 0, root.varnas.size, given.toVarnas(), emptyMap(), sutra)
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(nipatana(context), "6.4.29 gives the word ready-made.")
}
