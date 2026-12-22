package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.60 अजिव्रज्योश्च: the ज् of अज् and व्रज् stays: समाजः, परिव्राजः, परिव्राज्यम् (Kāśikā).
 */
object AjivrajyoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.60",
    text = "अजिव्रज्योश्च",
    hindiExplanation = "अज् और व्रज् के ज् को कवर्ग नहीं होता: समाजः, परिव्राज्यम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730060,
    role = SutraRole.Nishedha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val ids = setOf("01.0262", "01.0286")

    internal fun forbids(root: DerivationTerm): Boolean = root.sourceDhatuId in ids

    /** It acts by keeping 7.3.52 away. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.60 withholds the guttural of 7.3.52.")
}
