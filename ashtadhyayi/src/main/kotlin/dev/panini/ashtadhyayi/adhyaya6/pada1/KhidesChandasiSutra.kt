package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.52 खिदेश्छन्दसि: in the Veda the एच् of खिद् may be आ: चखाद, चिखेद. */
object KhidesChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.52", text = "खिदेश्छन्दसि",
    hindiExplanation = "वेद में खिद् के एच् को विकल्प से आ होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610052,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.8", "7.3.86"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.rootForAdesha("06.0172", "04.0066", "07.0012")?.takeIf { it.varnas.getOrNull(1) == Svara.I && context.meansLit && MinatiMinotiDingamLyapiCaSutra.ecVishaya(context) }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { context.replaceTermVarna(it.id, 1, listOf(Svara.AA), sutra) }, "6.1.52 gives खिद् आ in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.52 declined.", applied = false))
}
