package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.vartika.adhyaya6.pada4.NavIshthavatVartika
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.64 युवाल्पयोः कनन्यतरस्याम्: कनिष्ठ, कनीयस्, कनयति (णाविष्ठवत्), beside यविष्ठ, अल्पिष्ठ. */
object YuvalpayohKanAnyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.64", text = "युवाल्पयोः कनन्यतरस्याम्",
    hindiExplanation = "युवन् और अल्प को विकल्प से कन् आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530064,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.156", "6.4.155", "6.4.148", "6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = (state.taddhitaJunction()?.takeIf { it.affix.upadesha in setOf("इष्ठन्", "ईयसुँन्") } ?: NavIshthavatVartika.junction(state))?.takeIf { it.stem.surface in setOf("युवन्", "अल्प") }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && target(context) != null

    override val hasAlternatives: Boolean get() = true

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "5.3.64 declined.", applied = false))

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, "कन्".toVarnas(), emptyMap(), sutra), "$sutra substitutes for ${at.stem.surface} before ${at.affix.surface}.")
    }
}
