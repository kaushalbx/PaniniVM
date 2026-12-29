package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.61 ज्य च: ज्येष्ठ, ज्यायस् of प्रशस्य, beside श्रेष्ठ, श्रेयस्. */
object JyaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.61", text = "ज्य च",
    hindiExplanation = "प्रशस्य को ज्य आदेश भी होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530061,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("5.3.60", "6.4.155", "6.4.148", "6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.affix.upadesha in setOf("इष्ठन्", "ईयसुँन्") && it.stem.surface in setOf("प्रशस्य") }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && target(context) != null

    override val hasAlternatives: Boolean get() = true

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "5.3.61 declined: 5.3.60 gives श्र.", applied = false))

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, "ज्य".toVarnas(), emptyMap(), sutra), "$sutra substitutes for ${at.stem.surface} before ${at.affix.surface}.")
    }
}
