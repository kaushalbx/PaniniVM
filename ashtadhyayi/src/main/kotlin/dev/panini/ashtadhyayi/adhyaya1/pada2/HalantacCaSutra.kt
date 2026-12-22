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
 * 1.2.10 हलन्ताच्च: a सन् beginning with a झल् (no इट् before it) after a consonant that has an इक् vowel next to it is kit
 * (इक्समीपाद्धलः, Kāśikā): तुतुत्सति, बिभित्सति, बुभुत्सते — so 1.1.5 bars guṇa.
 */
object HalantacCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.10",
    text = "हलन्ताच्च",
    hindiExplanation = "इक् के समीप वाले हल् से परे झल् से आरम्भ होने वाला सन् कित् माना जाता है, जैसे बुभुत्सते।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120010,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val ik = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L)

    private fun san(context: DerivationState) = context.terms.withIndex().firstOrNull { (_, t) ->
        t.kind == TermKind.PRATYAYA && t.upadesha == "सन्" && !t.itProcessingPending
    }?.takeIf { (index, t) ->
        val root = context.terms.subList(0, index).lastOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.varnas.orEmpty()
        root.size >= 2 && root.last() is Vyanjana && (root[root.lastIndex - 1] in ik ||
            // हल् names the class (Kāśikā): the न् of तृंह् does not stand in the way, तितृक्षति.
            root[root.lastIndex - 1] in setOf<dev.panini.shiksha.Varna>(Vyanjana.NA, dev.panini.shiksha.Ayogavaha.ANUSVARA) && root.getOrNull(root.lastIndex - 2) in ik) &&
            t.varnas.firstOrNull() == Vyanjana.SA && sutra !in t.establishedBySutras &&
            context.allEffectiveTerms.none { it.id == "it-agama" && it.augmentTargetId == t.id } &&
            // An इट् standing just before the सन् is its own: तितृंहिषिता.
            context.terms.getOrNull(index - 1)?.upadesha != "इट्"
    }?.value

    override fun matches(context: DerivationState) = san(context) != null &&
        !dev.panini.ashtadhyayi.adhyaya7.pada2.SmipungRanjvashamSaniSutra.matches(context) &&
        // The optional इट् of 7.2.44 is settled first: तितृंहिषति beside तितृक्षति.
        !dev.panini.ashtadhyayi.adhyaya7.pada2.SvaratisutisuyatiSutra.matches(context) &&
        // Only a झलादि सन्: a root that takes इट् gets it first (बुबुन्दिषति).
        !dev.panini.ashtadhyayi.adhyaya7.pada2.ArdhadhatukasyedValadehSutra.matches(context)

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(san(context))
        return DerivationChange(context.replaceTerm(affix.id, affix.copy(establishedBySutras = affix.establishedBySutras + sutra)),
            "1.2.10 treats the झलादि सन् after a consonant next to an इक् vowel as kit.")
    }
}
