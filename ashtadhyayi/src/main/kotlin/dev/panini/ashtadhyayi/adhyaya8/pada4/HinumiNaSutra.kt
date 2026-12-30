package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.15 हिनुमीना — after an upasarga's र्/ष्, the न of हिनु (हि + श्नु) and of मीना (मीञ् + श्ना)
 * becomes ण: प्र + हिनोति → प्रहिणोति, प्र + मीनाति → प्रमीणाति. Roots by Dhātupāṭha upadeśa.
 */
object HinumiNaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.15",
    text = "हिनुमीना",
    hindiExplanation = "उपसर्ग के र्/ष् से परे हिनु और मीना के न् को ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840015,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val roots = mapOf("हि" to Vyanjana.HA, "मीञ्" to Vyanjana.MA)

    private fun target(state: DerivationState): Pair<String, Int>? = (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val verb = state.terms[i + 1]
        val initial = roots[verb.hinuRootUpadesha()] ?: return@firstNotNullOfOrNull null
        // The form begins with the root (or अट् + root); its vikaraṇa न is the first न after it.
        val start = if (verb.varnas.firstOrNull() == initial) 0
            else if (verb.varnas.firstOrNull() == Svara.A && verb.varnas.getOrNull(1) == initial) 1
            else return@firstNotNullOfOrNull null
        val nasal = (start + 1..verb.varnas.lastIndex).firstOrNull { verb.varnas[it] == Vyanjana.NA }
        UpasargadAsamasePiSutra.nasalAfterUpasarga(state, state.terms[i], verb, nasal)?.let { verb.id to it }
    } ?: joinedVerb(state)?.let { joined ->
        // प्र + अहिनोत्: प्राहिणोत्.
        if (joined.word.varnas[joined.rootAt] != roots[joined.verb.hinuRootUpadesha()]) null
        else joined.nasalInReach((joined.rootAt + 1..joined.word.varnas.lastIndex).firstOrNull { joined.word.varnas[it] == Vyanjana.NA })?.let { joined.word.id to it }
    }

    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.NNA), sutra),
            "8.4.15: the न of हिनु/मीना becomes ण after the upasarga.")
    }
}
