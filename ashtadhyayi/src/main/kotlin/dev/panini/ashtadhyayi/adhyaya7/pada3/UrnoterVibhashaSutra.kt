package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.90 ऊर्णोतेर्विभाषा: प्रोर्णौति, प्रोर्णोति; but प्रोर्णवानि (Kāśikā). The vṛddhi is 7.3.89's; this sūtra gives the guṇa beside it.
 */
object UrnoterVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.90",
    text = "ऊर्णोतेर्विभाषा",
    hindiExplanation = "ऊर्णु को हलादि पित् सार्वधातुक परे विकल्प से वृद्धि होती है: प्रोर्णौति, प्रोर्णोति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 3,
    optional = true,
    kramaValue = 730090,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    internal fun governs(context: DerivationState) = context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId == "02.0034" }

    // 7.3.91 गुणोऽपृक्ते always gives guṇa before an ending of one consonant: प्रौर्णोत्.
    override fun matches(context: DerivationState) = governs(context) && UtoVrddhirLukiHaliSutra.matches(context) && !GunoPrkteSutra.matches(context)

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.sourceDhatuId == "02.0034" }
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.O), sutra), "7.3.90: guṇa instead of vṛddhi.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.3.90 declined: the vṛddhi of 7.3.89 stands.", applied = false))
}
