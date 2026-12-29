package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.87: before the second case, though its endings have substitutes: त्वाम्, आवाम्, अस्मान्.
 */
object DvitiyayamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.87",
    text = "द्वितीयायां च",
    hindiExplanation = "द्वितीया विभक्ति परे युष्मद् और अस्मद् के अन्त्य को आ आदेश होता है: त्वाम्, माम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720087,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, suffix) = context.personalPronounBeforeSup() ?: return false
        return stem.varnas.lastOrNull() == Vyanjana.DA && stem.pendingBaseComposition == null && suffix.sourceSupAffix?.vibhakti == Vibhakti.DVITIYA
    }

    override fun apply(context: DerivationState) = DerivationChange(context.pronounFinalAa(sutra), "7.2.87 puts आ for the last sound of the pronoun.")
}
