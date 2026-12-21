package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.91 गुणोऽपृक्ते: प्रौर्णोत्, प्रौर्णोः.
 */
object GunoPrkteSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.91",
    text = "गुणोऽपृक्ते",
    hindiExplanation = "ऊर्णु को अपृक्त हल् पित् सार्वधातुक परे गुण होता है: प्रौर्णोत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730091,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = UrnoterVibhashaSutra.governs(context) && UtoVrddhirLukiHaliSutra.matches(context) && context.terms.last().varnas.size == 1

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.sourceDhatuId == "02.0034" }
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.O), sutra), "7.3.91 gives ऊर्णु guṇa before an ending of one consonant.")
    }
}
