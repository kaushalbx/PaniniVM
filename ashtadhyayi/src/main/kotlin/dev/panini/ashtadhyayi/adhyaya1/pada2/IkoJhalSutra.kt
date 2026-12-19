package dev.panini.ashtadhyayi.adhyaya1.pada2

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
 * 1.2.9 इको झल्: सन् beginning with a झल् (no इट् before it) after a root ending in an इक् vowel is kit: चिकीर्षति
 * (7.1.100 then reads it), बुभूषति, चिचीषति.
 */
object IkoJhalSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.9",
    text = "इको झल्",
    hindiExplanation = "इक् पर समाप्त होने वाले धातु के बाद झल् से आरम्भ होने वाला सन् कित् माना जाता है, जैसे चिकीर्षति।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120009,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val ik = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L)

    private fun san(context: DerivationState) = context.terms.withIndex().firstOrNull { (_, t) ->
        t.kind == TermKind.PRATYAYA && t.upadesha == "सन्" && !t.itProcessingPending
    }?.takeIf { (index, t) ->
        val root = context.terms.subList(0, index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        root?.varnas?.lastOrNull() in ik && t.varnas.firstOrNull() == Vyanjana.SA && sutra !in t.establishedBySutras &&
            context.allEffectiveTerms.none { it.id == "it-agama" && it.augmentTargetId == t.id }
    }?.value

    // सन् is jhal-initial only if no इट् is due to it: 7.2.74 gives पूङ् and स्मि one (पिपविषते), so wait for it.
    override fun matches(context: DerivationState) = san(context) != null &&
        !dev.panini.ashtadhyayi.adhyaya7.pada2.SmipungRanjvashamSaniSutra.matches(context)

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(san(context))
        return DerivationChange(context.replaceTerm(affix.id, affix.copy(establishedBySutras = affix.establishedBySutras + sutra)),
            "1.2.9 treats the झलादि सन् after an इक्-final root as kit.")
    }
}
