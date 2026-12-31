package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.3 पूर्वपदात्संज्ञायामगः: in a name, a र्/ष् of the prior member makes the न् of the later one ण्, unless the
 * prior member ends in ग्. Kāśikā: द्रुणसः, वार्ध्रीणसः, खरणसः; अगः: ऋगयनम्.
 */
object PurvapadatSamjnayamAgahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.3",
    text = "पूर्वपदात्संज्ञायामगः",
    hindiExplanation = "संज्ञा में गकारान्त से भिन्न पूर्वपद के र्/ष् से परे उत्तरपद के नकार को णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840003,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.SAMJNA) { left, _ -> left.varnas.lastOrNull() != Vyanjana.GA }
    /**
     * The members whose vowels have become one (अक्ष + ऊहिनी, नर + अयन) are one term: its first member runs up to the vowel both share, and the
     * न् that a र् or ष् of that member reaches past it is the later member's: अक्षौहिणी, नारायण.
     */
    private fun mergedSite(state: DerivationState): Pair<DerivationTerm, Int>? {
        if (!state.context.has(DerivationalEnvironment.SAMASA_PURVAPADA) || !state.context.has(DerivationalEnvironment.SAMJNA)) return null
        return state.terms.firstNotNullOfOrNull { term ->
            val shared = term.completedPadaOrigins.indexOfFirst { it.size > 1 }.takeIf { it > 0 } ?: return@firstNotNullOfOrNull null
            reachedMemberNa(term.varnas.take(shared), term.varnas.drop(shared))?.let { term to shared + it }
        }
    }
    private fun found(state: DerivationState) = site(state) ?: mergedSite(state)
    override fun matches(context: DerivationState) = found(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(found(context)), sutra, "in a name")
}
