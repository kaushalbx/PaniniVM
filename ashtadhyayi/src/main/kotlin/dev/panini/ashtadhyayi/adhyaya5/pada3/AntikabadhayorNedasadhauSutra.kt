package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.63 अन्तिकबाढयोर्नेदसाधौ: नेदिष्ठ, नेदीयस्; साधिष्ठ, साधीयस्. */
object AntikabadhayorNedasadhauSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.63", text = "अन्तिकबाढयोर्नेदसाधौ",
    hindiExplanation = "अन्तिक को नेद और बाढ को साध आदेश होता है।",
    type = SutraType.NITYA, chapter = 5, pada = 3, optional = false, kramaValue = 530063,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.155", "6.4.148", "6.4.146"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.affix.upadesha in setOf("इष्ठन्", "ईयसुँन्") && it.stem.surface in setOf("अन्तिक", "बाढ") }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, (if (at.stem.surface == "बाढ") "साध" else "नेद").toVarnas(), emptyMap(), sutra), "$sutra substitutes for ${at.stem.surface} before ${at.affix.surface}.")
    }
}
