package dev.panini.ashtadhyayi.vartika.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource
import dev.panini.ashtadhyayi.adhyaya8.pada3.haClusterBoundary


/** Vārttika on 8.3.26: before a ह् with य्, व् or ल् after it, a pada-final म् optionally becomes the nasal य्ँ, व्ँ or ल्ँ: किय्ँह्यः or किंह्यः. */
object YavalapareYavalaVaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.3.26:yavalapare", text = "यवलपरे यवला वा",
    hindiExplanation = "ह्य, ह्व, ह्ल परे पदान्त म् को विकल्प से अनुनासिक य्, व्, ल् होते हैं।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 3, optional = true, kramaValue = 830026, role = SutraRole.Apavada, action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY, stage = SutraStage.SANDHI, blocks = setOf("8.3.23"),
), DerivationSutra {
    override val source = SutraSource.Vartika("8.3.26", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.3.26.htm")

    private fun target(state: DerivationState) = listOf(Vyanjana.YA, Vyanjana.VA, Vyanjana.LA).firstNotNullOfOrNull { sound -> haClusterBoundary(state, sound)?.let { it to sound } }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (at, sound) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(at.left.id, at.left.varnas.lastIndex, listOf(sound), sutra, nasalizedReplacement = true),
            "$text: the म् of ${at.left.surface} becomes a nasal ${sound.devanagari}.")
    }
}
