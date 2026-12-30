package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.15 यमो गन्धने: उदायत, उदायसाताम्; elsewhere उदायंस्त पादम्. */
object YamoGandhaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.15", text = "यमो गन्धने",
    hindiExplanation = "सूचन अर्थ में यम् से पर सिच् आत्मनेपद में कित् होता है।",
    type = SutraType.APAVADA, chapter = 1, pada = 2, optional = false, kramaValue = 120015,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun affix(context: DerivationState): DerivationTerm? = jhaladiAtmanepadaSic(context)?.let { (root, affix) ->
        affix.takeIf { sutra !in it.establishedBySutras && it.upadesha == "सिँच्" && root.sourceDhatuId == "01.1139" && context.says(DerivationalEnvironment.GANDHANA) } }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) = DerivationChange(markKit(context, requireNotNull(affix(context)), sutra, "").state, "1.2.15 makes the affix kit.")
}
