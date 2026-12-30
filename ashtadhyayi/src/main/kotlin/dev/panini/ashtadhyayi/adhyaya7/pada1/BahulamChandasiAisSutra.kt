package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.10 बहुलं छन्दसि: नद्यैः after a stem not in अ; देवेभिः, सर्वेभिः after one in अ. */
object BahulamChandasiAisSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.10", text = "बहुलं छन्दसि",
    hindiExplanation = "वेद में भिस् को बहुल करके ऐस् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710010,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.9"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun nadi(context: DerivationState) = context.stemBeforeSup()?.let { (stem, sup) -> stem.upadesha == "नदी" && sup.sourceSupAffix == SupAffix.BHIS && sup.varnas.firstOrNull() == Vyanjana.BHA && !sup.itProcessingPending } == true

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && (AtoBhisAisSutra.gives(context) || nadi(context))

    override fun apply(context: DerivationState) = DerivationChange(if (nadi(context)) context.replaceWholeAffix(context.terms.last().id, listOf(Svara.AI, Vyanjana.SA), sutra, WholeAffixDesignationPolicy.Consume) else context.retaining(sutra), "7.1.10: in the Veda ऐस् comes where 7.1.9 does not give it, and stays away where it does.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.10 declined.", applied = false))
}
