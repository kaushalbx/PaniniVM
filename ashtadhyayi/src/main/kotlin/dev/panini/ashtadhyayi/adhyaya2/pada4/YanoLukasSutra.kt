package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.shiksha.Samjna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 2.4.74 यङोऽचि च: यङ् goes by luk before the affix अच्, and by बहुलम् elsewhere too, in the Veda and in common speech:
 * लालपीति, वावदीति (Kāśikā). Done as soon as यङ् is there; the root is still doubled and its abhyāsa shaped, since the
 * affix's effects remain (1.1.62, and 7.4.82 and 7.4.91 name the luk).
 */
object YanoLukasSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.74",
    text = "यङोऽचि च",
    hindiExplanation = "यङ् का लुक् अच् प्रत्यय परे रहते और बहुल से अन्यत्र भी होता है, जैसे लालपीति।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240074,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val isYanLukRequested = context.samjnas.any { it.samjna == Samjna.YAN_LUK }
        val yanTerm = context.terms.firstOrNull { it.upadesha == "यङ्" }
        return isYanLukRequested && yanTerm != null
    }

    override fun apply(context: DerivationState): DerivationChange {
        val yanTerm = context.terms.first { it.upadesha == "यङ्" }
        val consumed = context.replaceWholeAffix(
            id = yanTerm.id,
            surface = "",
            sutra = sutra,
            policy = WholeAffixDesignationPolicy.Consume,
        )
        return DerivationChange(
            state = consumed.removeTerm(yanTerm.id, sutra).copy(
                stage = maxOf(context.stage, DerivationStage.ANGAKARYA),
            ),
            explanation = "2.4.74 performs luk-elision of यङ् affix."
        )
    }
}
