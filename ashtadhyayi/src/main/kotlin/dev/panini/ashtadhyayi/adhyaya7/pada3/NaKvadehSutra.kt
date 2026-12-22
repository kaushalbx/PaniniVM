package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.59 न क्वादेः: the च् or ज् of a root that begins with a guttural stays: कूजः, गर्जः, खर्ज्यम् (Kāśikā).
 */
object NaKvadehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.59",
    text = "न क्वादेः",
    hindiExplanation = "कवर्ग से आरम्भ होने वाली धातु के च् और ज् को कवर्ग नहीं होता: गर्ज्यम्, कूज्यम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730059,
    role = SutraRole.Nishedha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    internal fun forbids(root: DerivationTerm): Boolean = root.varnas.firstOrNull() in setOf<Varna?>(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA)

    /** It acts by keeping 7.3.52 away. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.59 withholds the guttural of 7.3.52.")
}
