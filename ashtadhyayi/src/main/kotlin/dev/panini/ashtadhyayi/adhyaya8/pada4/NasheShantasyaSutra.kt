package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.36 नशेः षान्तस्य: नश् whose श् has become ष् keeps its न after an upasarga: प्रनष्टः, परिनष्टः; but प्रणश्यति.
 */
object NasheShantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.36",
    text = "नशेः षान्तस्य",
    hindiExplanation = "ष् पर समाप्त होने वाले नश् धातु के न् को उपसर्ग के बाद भी ण् नहीं होता, जैसे प्रनष्टः।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840036,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? = (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val prefix = state.terms[i]
        val verb = state.terms[i + 1]
        if (!UpasargadAsamasePiSutra.isNashShanta(verb) || sutra in verb.establishedBySutras) return@firstNotNullOfOrNull null
        UpasargadAsamasePiSutra.nasalAfterUpasarga(state, prefix, verb, UpasargadAsamasePiSutra.rootNasal(verb))?.let { verb to it }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (term, index) = requireNotNull(site(context))
        return DerivationChange(context.retainTermVarna(term.id, index, Vyanjana.NA, sutra), "8.4.36: the न stays.")
    }
}
