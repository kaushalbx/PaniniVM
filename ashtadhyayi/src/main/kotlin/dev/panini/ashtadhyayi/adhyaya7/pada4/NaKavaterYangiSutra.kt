package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.63 न कवतेर्यङि: before यङ्, the abhyāsa of कवति (कुङ् शब्दे, भ्वादि) keeps its कु sound: कोकूयते. The तुदादि
 * कुङ् (कुवते) is not कवति: चोकूयते.
 */
object NaKavaterYangiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.63",
    text = "न कवतेर्यङि",
    hindiExplanation = "यङ् परे रहते कवति (कु शब्दे) धातु के अभ्यास के कवर्ग को चवर्ग नहीं होता, जैसे कोकूयते।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740063,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    /** The abhyāsa of कवति before यङ्, still with its क्. */
    fun forbids(context: DerivationState): Boolean {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        return root.sourceDhatuId == "01.1103" && context.allEffectiveTerms.any { it.upadesha == "यङ्" } &&
            abhyasa.varnas.firstOrNull() == Vyanjana.KA
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && forbids(context)

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        return DerivationChange(context.retainTermVarna(abhyasa.id, 0, Vyanjana.KA, sutra), "7.4.63: the abhyāsa keeps क्.")
    }
}
