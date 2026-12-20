package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.63 दीङो युडचि क्ङिति: after दीङ् a vowel-initial kit or ṅit ārdhadhātuka affix takes युट्: उपदिदीये, उपदिदीयाते.
 * Because it is taught, it is not asiddha for the यण् of 6.4.82 (Kāśikā).
 */
object DingoYudaciKngitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.63",
    text = "दीङो युडचि क्ङिति",
    hindiExplanation = "अजादि कित्-ङित् प्रत्यय को दीङ् के बाद युट् आगम होता है: उपदिदीये।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640063,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("6.4.82", "6.4.77"),
), DerivationSutra {
    private fun index(context: DerivationState): Int? {
        if (sutra in context.appliedSutras || !context.meansLit || context.terms.none { it.id == "abhyasa" }) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "04.0029" }
        val root = context.terms.getOrNull(index)?.takeIf { it.varnas.lastOrNull() == Svara.II } ?: return null
        val following = context.followingAffix(root) ?: return null
        return (index + 1).takeIf { following.firstVarna is Svara && context.isKngit(following.affix) }
    }

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(index(context))
        val yut = DerivationTerm("yut", "युँट्", TermKind.AGAMA, upadesha = "युँट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = context.terms[index].id, mergeIntoAugmentTarget = false)
        return DerivationChange(context.copy(terms = context.terms.take(index) + yut + context.terms.drop(index)),
            "6.4.63 adds युट् to the affix after दीङ्.")
    }
}
