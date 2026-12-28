package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.117 यजुष्युरः: in a yajus the ओ of उरस् stays before अ: उरो अन्तरिक्षम्. Others read यजुष्युरो, of उरु in address (उरो अन्तरिक्षे
 * सजूः); the word before अ is उरो either way. A yajus has no quarters, so 6.1.115 does not reach it.
 */
object YajushyUrahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.117",
    text = "यजुष्युरः",
    hindiExplanation = "यजुस् में एङन्त उरस् शब्द अ परे प्रकृति से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610117,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = engSandhis,
), DerivationSutra {
    private val uro = "उरो".toVarnas()

    private fun target(state: DerivationState) = if (!state.isYajus()) null else state.engBeforeAt { left, _ -> left.varnas == uro }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.keepBoundary(requireNotNull(target(context)), engSandhis, sutra),
        "6.1.117 keeps the final ए or ओ and the अ after it as they are (प्रकृत्या).")
}
