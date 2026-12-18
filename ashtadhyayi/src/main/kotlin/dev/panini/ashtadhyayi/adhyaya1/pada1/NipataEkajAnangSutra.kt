package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 1.1.14 निपात एकाजनाङ्: a nipāta that is a single vowel, other than आङ्, is pragṛhya. Kāśikā: इ इन्द्रं पश्य,
 * उ उत्तिष्ठ, आ एवं नु मन्यसे; but आङ् (ईषदर्थे क्रियायोगे मर्यादाभिविधौ च) joins: आ + उदकान्तात् is ओदकान्तात्.
 */
object NipataEkajAnangSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.14",
    text = "निपात एकाजनाङ्",
    hindiExplanation = "आङ् को छोड़कर केवल एक स्वर वाला निपात प्रगृह्य होता है।",
    type = SutraType.SAMJNA,
    chapter = 1,
    pada = 1,
    optional = false,
    kramaValue = 110014,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = nipatas(context).filter { term ->
        term.varnas.size == 1 && term.varnas.single() is Svara && term.upadesha != "आङ्" &&
            !isUnBeforeIti(context, term) // 1.1.17 उञः makes that one optional
    }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.14 designates a nipāta of a single vowel, not आङ्, as pragṛhya.")
}
