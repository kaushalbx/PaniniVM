package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.42 ध्वमो ध्वात्: अन्तरेवोष्माणं वारयध्वात्. */
object DhvamoDhvatSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.42", text = "ध्वमो ध्वात्",
    hindiExplanation = "वेद में ध्वम् को ध्वात् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710042,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LOT && context.terms.last().let { it.upadesha == "ध्वम्" && it.varnas == "ध्वम्".toVarnas() }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceWholeAffix(context.terms.last().id, "ध्वात्".toVarnas(), sutra, WholeAffixDesignationPolicy.Consume), "7.1.42 puts ध्वात् for ध्वम्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.42 declined.", applied = false))
}
