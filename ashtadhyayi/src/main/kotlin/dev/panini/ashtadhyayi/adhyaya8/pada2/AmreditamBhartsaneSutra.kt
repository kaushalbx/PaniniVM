package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.95 आम्रेडितं भर्त्सने: in a threat the repeated word (the āmreḍita) is pluta, wherever the pair stands: चौरचौर३,
 * दस्यो दस्यो३ घातयिष्यामि त्वा. Vārttika भर्त्सने पर्यायेण: either one may be, so also चौर३ चौर.
 */
object AmreditamBhartsaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.95", text = "आम्रेडितं भर्त्सने",
    hindiExplanation = "भर्त्सन में आम्रेडित की टि को प्लुत होता है; वार्त्तिक से पर्याय से पूर्व को भी।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820095,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI, blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    override val hasAlternatives = true
    private fun pair(state: DerivationState) = if (!state.env(DerivationalEnvironment.BHARTSANA)) null
        else state.terms.filter { it.surface.isNotEmpty() }.zipWithNext().firstOrNull { (a, b) ->
            a.word() == b.word() && unmarked(state, a) && unmarked(state, b)
        }
    override fun matches(context: DerivationState) = pair(context) != null
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (first, second) = requireNotNull(pair(state))
        return listOf(markPluta(state, second, "as the āmreḍita of a threat", sutra),
            markPluta(state, first, "as the first of the pair in a threat (vārttika भर्त्सने पर्यायेण)", sutra))
    }
    override fun apply(context: DerivationState) = applyAll(context).first()
}
