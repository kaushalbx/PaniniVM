package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya8.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.121 अवपथासि च: in a yajus a pada-final ए or ओ stays before अवपथाः when its अ is anudātta: त्री रुद्रेभ्यो अवपथाः. After यद् the verb
 * keeps its accent (8.1.30), so यद्रुद्रेभ्योऽवपथाः. The accent is stated by the speaker.
 */
object AvapathasiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.121",
    text = "अवपथासि च",
    hindiExplanation = "यजुस् में अनुदात्त अवपथाः शब्द परे एङ् प्रकृति से रहता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610121,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = engSandhis,
), DerivationSutra {
    private val word = wordForms("अवपथाः")

    private fun target(state: DerivationState) = if (!state.isYajus()) null else state.engBeforeAt { _, right -> right.beginsAnudatta() && right.isWord(word) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.keepBoundary(requireNotNull(target(context)), engSandhis, sutra),
        "6.1.121 keeps the final ए or ओ and the अ after it as they are (प्रकृत्या).")
}
