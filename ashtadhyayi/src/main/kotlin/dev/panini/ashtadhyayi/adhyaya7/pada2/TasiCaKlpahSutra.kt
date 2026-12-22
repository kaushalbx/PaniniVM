package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.60 तासि च क्लृपः: in the parasmaipada तास् and a स्-initial ārdhadhātuka after कृप् take no इट्: कल्प्ता, कल्प्स्यति, चिकॢप्सति; but कल्पिता,
 * कल्पिष्यते, चिकल्पिषते (Kāśikā).
 */
object TasiCaKlpahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.60",
    text = "तासि च क्लृपः",
    hindiExplanation = "कृप् से परे तास् और सकारादि आर्धधातुक को परस्मैपद में इट् नहीं होता: कल्प्ता, कल्प्स्यति, चिक्लृप्सति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720060,
    role = SutraRole.Nishedha,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val roots = setOf("01.0866")

    /** The इट् of [affix] after [root] is withheld in this derivation. */
    internal fun forbids(context: DerivationState, root: DerivationTerm?, affix: DerivationTerm?): Boolean = root?.sourceDhatuId in roots &&
        context.effectiveContext.rupa.pada == PadaType.PARASMAIPADA && affix?.upadesha in setOf("स्य", "सन्", "तासि", "तासिँ")

    /** It acts by keeping 7.2.35 and 7.2.44 away. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.60 withholds इट् in the parasmaipada.")
}
