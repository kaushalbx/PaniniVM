package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** गॄ निगरणे (तुदादि), the root of 8.2.20 and 8.2.21, with the र् its ॠ has become (गिर्). */
internal fun DerivationState.giraRoot(): Pair<DerivationTerm, Int>? {
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    if (root.sourceDhatuId != "06.0146") return null
    val ra = root.varnas.indexOfLast { it == Vyanjana.RA }.takeIf { it >= 0 } ?: return null
    return root to ra
}

/**
 * 8.2.20 ग्रो यङि: before यङ्, the र् of गॄ (निगरणे) becomes ल्: निजेगिल्यते.
 */
object GroYangiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.20",
    text = "ग्रो यङि",
    hindiExplanation = "यङ् परे रहते गॄ (निगलना) धातु के र् को ल् होता है, जैसे निजेगिल्यते।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820020,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = context.giraRoot()?.takeIf { (root, _) ->
        val next = context.terms.dropWhile { it.id != root.id }.drop(1).firstOrNull { it.varnas.isNotEmpty() }
        next?.upadesha == "यङ्"
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, ra) = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(root.id, ra, listOf(Vyanjana.LA), sutra), "8.2.20: the र् of गॄ becomes ल्.")
    }
}
