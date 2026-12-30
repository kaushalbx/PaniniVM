package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.13 वा गमः: संगंसीष्ट, संगसीष्ट; समगंस्त, समगत. */
object VaGamahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.13", text = "वा गमः",
    hindiExplanation = "गम् से पर झलादि लिङ् और सिच् आत्मनेपद में विकल्प से कित् होते हैं।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 2, optional = true, kramaValue = 120013,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    private fun affix(context: DerivationState): DerivationTerm? = jhaladiAtmanepadaSic(context)?.let { (root, affix) ->
        affix.takeIf { sutra !in it.establishedBySutras && root.sourceDhatuId == "01.1137" } }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) = DerivationChange(markKit(context, requireNotNull(affix(context)), sutra, "").state, "1.2.13 makes the affix kit.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.2.13 declined.", applied = false))
}
