package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.66 यजयाचरुचप्रवचर्चश्च: before ण्यत् the last sound of यज्, याच्, रुच्, ऋच् (and प्र + वच्) stays: याज्यम्, याच्यम्, रोच्यम्, अर्च्यम् (Kāśikā).
 */
object YajayacaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.66",
    text = "यजयाचरुचप्रवचर्चश्च",
    hindiExplanation = "ण्यत् परे रहते यज्, याच्, रुच् और ऋच् के अन्त्य को कवर्ग नहीं होता: याज्यम्, याच्यम्, रोच्यम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730066,
    role = SutraRole.Nishedha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val ids = setOf("01.1157", "01.1001", "01.0847", "06.0022", "01.1141") // the last is त्यज्, by the vārttika: त्याज्य

    internal fun forbids(root: DerivationTerm, affix: DerivationTerm): Boolean = affix.matchesAffix(KrtAffix.NYAT) && root.sourceDhatuId in ids

    /** It acts by keeping 7.3.52 away. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.66 withholds the guttural of 7.3.52.")
}
