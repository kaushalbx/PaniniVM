package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.120 अनुदात्ते च कुधपरे: in a yajus a pada-final ए or ओ stays before an anudātta अ with a guttural or ध् after it: अयं नो अग्निः, अयं सो अध्वरः;
 * not before an udātta अ (अधोऽग्रे), nor before another sound (सोऽयमग्निः). The accent is stated by the speaker.
 */
object AnudatteCaKudhapareSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.120",
    text = "अनुदात्ते च कुधपरे",
    hindiExplanation = "यजुस् में कवर्ग या धकार जिसके बाद हो ऐसे अनुदात्त अ के परे एङ् प्रकृति से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610120,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = engSandhis,
), DerivationSutra {
    private val kudha = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA, Vyanjana.DHA)

    private fun target(state: DerivationState) = if (!state.isYajus()) null else state.engBeforeAt { _, right -> right.beginsAnudatta() && right.varnas.getOrNull(1) in kudha }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.keepBoundary(requireNotNull(target(context)), engSandhis, sutra),
        "6.1.120 keeps the final ए or ओ and the अ after it as they are (प्रकृत्या).")
}
