package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.62 वृद्धस्य च: ज्येष्ठ, ज्यायस् of वृद्ध, beside वर्षिष्ठ, वर्षीयस् by 6.4.157. */
object VrddhasyaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.62", text = "वृद्धस्य च",
    hindiExplanation = "वृद्ध को भी ज्य आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, optional = true, kramaValue = 530062,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.157", "6.4.155", "6.4.148", "6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.affix.upadesha in setOf("इष्ठन्", "ईयसुँन्") && it.stem.surface in setOf("वृद्ध") }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && target(context) != null

    override val hasAlternatives: Boolean get() = true

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "5.3.62 declined: 6.4.157 gives वर्षि.", applied = false))

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, "ज्य".toVarnas(), emptyMap(), sutra), "$sutra substitutes for ${at.stem.surface} before ${at.affix.surface}.")
    }
}
