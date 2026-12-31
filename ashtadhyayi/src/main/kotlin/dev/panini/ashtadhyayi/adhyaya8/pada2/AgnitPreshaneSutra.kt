package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.92 अग्नीत्प्रेषणे परस्य च: in the dispatch of the agnīdh, the first vowel and the next are pluta: ओ३ श्रा३वय,
 * आ३ श्रा३वय. The Kāśikā limits it to this call by vyavasthita vibhāṣā.
 */
object AgnitPreshaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.92", text = "अग्नीत्प्रेषणे परस्य च",
    hindiExplanation = "अग्नीत् के प्रेषण में आदि और उसके परवर्ती को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820092,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    private val openers = setOf("ओ".toVarnas(), "आ".toVarnas())
    private fun site(state: DerivationState) = if (!state.env(DerivationalEnvironment.AGNIT_PRESHANA)) null
        else state.terms.zipWithNext().firstOrNull { (a, b) -> a.word() in openers && b.word() == "श्रावय".toVarnas() && !state.hasAnyPluta(a) }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (first, next) = requireNotNull(site(context))
        return DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(first.id, Samjna.Phono.PLUTA), vowelPluta(next, next.varnas.indexOfFirst { it is Svara }))),
            "$sutra: ${first.surface} and the first vowel of ${next.surface} are pluta.")
    }
}
