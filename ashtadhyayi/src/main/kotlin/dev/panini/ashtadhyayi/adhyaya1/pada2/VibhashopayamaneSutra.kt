package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.16 विभाषोपयमने: उपायत कन्याम्, उपायंस्त कन्याम्. */
object VibhashopayamaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.16", text = "विभाषोपयमने",
    hindiExplanation = "विवाह अर्थ में यम् से पर सिच् आत्मनेपद में विकल्प से कित् होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 2, optional = true, kramaValue = 120016,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun affix(context: DerivationState): DerivationTerm? = jhaladiAtmanepadaSic(context)?.let { (root, affix) ->
        affix.takeIf { sutra !in it.establishedBySutras && it.upadesha == "सिँच्" && root.sourceDhatuId == "01.1139" && context.says(DerivationalEnvironment.SVAKARANA) } }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) = DerivationChange(markKit(context, requireNotNull(affix(context)), sutra, "").state, "1.2.16 makes the affix kit.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.2.16 declined.", applied = false))
}
