package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.term
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** Optional external-pada nasal assimilation. The suffix-specific obligatory
 * varttika has a separate domain and is not inferred from a following spelling.
 */
object YaroAnunasikeAnunasikoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.45",
    text = "यरोऽनुनासिकेऽनुनासिको वा",
    hindiExplanation = "पदान्त यर् का अनुनासिक परे होने पर विकल्प से अनुनासिक आदेश होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840045,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = yarNasalTarget(context, inPratyaya = false) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (term, replacement) = requireNotNull(yarNasalTarget(context, inPratyaya = false))
        return DerivationChange(
            context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(replacement.varna), sutra,
                nasalizedReplacement = replacement.nasalized),
            "8.4.45 optionally replaces pada-final yar with its nasal counterpart before an anunāsika.",
        )
    }
}
