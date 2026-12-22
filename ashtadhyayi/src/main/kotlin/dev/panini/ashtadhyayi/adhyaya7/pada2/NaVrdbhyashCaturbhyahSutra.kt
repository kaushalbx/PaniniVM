package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.59 न वृद्भ्यश्चतुर्भ्यः: in the parasmaipada a स्-initial ārdhadhātuka after वृत्, वृध्, शृध् and स्यन्द् takes no इट्: वर्त्स्यति, विवृत्सति; but
 * वर्तिष्यते, विवर्तिषते (Kāśikā).
 */
object NaVrdbhyashCaturbhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.59",
    text = "न वृद्भ्यश्चतुर्भ्यः",
    hindiExplanation = "वृत्, वृध्, शृध् और स्यन्द् से परे सकारादि आर्धधातुक को परस्मैपद में इट् नहीं होता: वर्त्स्यति, विवृत्सति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720059,
    role = SutraRole.Nishedha,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val roots = setOf("01.0862", "01.0863", "01.0864", "01.0865")

    /** The इट् of [affix] after [root] is withheld in this derivation. */
    internal fun forbids(context: DerivationState, root: DerivationTerm?, affix: DerivationTerm?): Boolean = root?.sourceDhatuId in roots &&
        context.effectiveContext.rupa.pada == PadaType.PARASMAIPADA && affix?.upadesha in setOf("स्य", "सन्")

    /** It acts by keeping 7.2.35 and 7.2.44 away. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.59 withholds इट् in the parasmaipada.")
}
