package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.20 न वशः: वश् takes no samprasāraṇa before यङ्: वावश्यते; but उष्टः, उशन्ति (Kāśikā). It acts by keeping 6.1.16 away.
 */
object NaVashahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.20",
    text = "न वशः",
    hindiExplanation = "यङ् परे रहते वश् को सम्प्रसारण नहीं होता: वावश्यते।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610020,
    role = SutraRole.Nishedha,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** 6.1.16 may not act on वश् here. */
    internal fun forbids(context: DerivationState): Boolean = context.terms.any { it.sourceDhatuId == "02.0075" } &&
        context.terms.any { it.upadesha == "यङ्" && it.varnas.isNotEmpty() }

    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.20 keeps samprasāraṇa from वश् before यङ्.")
}
