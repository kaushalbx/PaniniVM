package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.86: before an ending that has no substitute; a vowel-initial one has 7.2.89: युष्माभिः, अस्मासु, आवाभ्याम्.
 */
object YushmadasmadorAnadeseSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.86",
    text = "युष्मदस्मदोरनादेशे",
    hindiExplanation = "आदेशरहित हलादि विभक्ति परे युष्मद् और अस्मद् के अन्त्य को आ आदेश होता है: युष्माभिः, अस्मासु।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720086,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, suffix) = context.personalPronounBeforeSup() ?: return false
        return stem.varnas.lastOrNull() == Vyanjana.DA && stem.pendingBaseComposition == null && suffix.isUnreplacedPronounSup() &&
            suffix.sourceSupAffix !in setOf(SupAffix.BHYAS_4, SupAffix.BHYAS_5) && // 7.1.30 and 7.1.31 replace these
            suffix.varnas.firstOrNull() is Vyanjana && suffix.sourceSupAffix?.vibhakti !in setOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA)
    }

    override fun apply(context: DerivationState) = DerivationChange(context.pronounFinalAa(sutra), "7.2.86 puts आ for the last sound of the pronoun.")
}
