package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya8.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.119 अङ्ग इत्यादौ च: in a yajus the ए of अङ्ग stays before अ, and so does the ए or ओ before the अ that begins अङ्ग:
 * ऐन्द्रः प्राणो अङ्गे अङ्गे अदीध्यत्.
 */
object AngaItyadauCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.119",
    text = "अङ्ग इत्यादौ च",
    hindiExplanation = "यजुस् में अङ्ग शब्द का एङ्, और उससे पूर्व का एङ् उसके अ परे, प्रकृति से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610119,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = engSandhis,
), DerivationSutra {
    private val ange = "अङ्गे".toVarnas()
    private val forms = aStemForms("अङ्ग")

    private fun target(state: DerivationState) = if (!state.isYajus()) null else state.engBeforeAt { left, right -> left.varnas == ange || right.isFormOf("अङ्ग", forms) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.keepBoundary(requireNotNull(target(context)), engSandhis, sutra),
        "6.1.119 keeps the final ए or ओ and the अ after it as they are (प्रकृत्या).")
}
