package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.68 विभाषा गमहनविदविशाम्: क्वसु optionally takes इट् after गम्, हन्, the तुदादि विद् and विश्: जग्मिवान्/जगन्वान्,
 * जघ्निवान्/जघन्वान्; with दृशेश्च (vārttika) ददृशिवान्/ददृश्वान् (Kāśikā).
 */
object VibhashaGamahanaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.68",
    text = "विभाषा गमहनविदविशाम्",
    hindiExplanation = "गम्, हन्, विद् (लाभे) और विश् से परे वसु को विकल्प से इट् होता है, जैसे जग्मिवान्, जगन्वान्।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = true,
    kramaValue = 720068,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private val roots = setOf("गमॢँ", "हनँ", "विदॢँ", "विशँ", "दृशिँर्")
    private fun index(context: DerivationState) = context.kvasuAwaitingIt()?.takeIf { i ->
        sutra !in context.appliedSutras && context.terms.any { it.id == "abhyasa" } &&
            context.terms[i - 1].sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } in roots
    }
    override fun matches(context: DerivationState) = index(context) != null
    override fun apply(context: DerivationState) = DerivationChange(context.insertKvasuIt(requireNotNull(index(context)), sutra), "7.2.68 optionally gives क्वसु इट्.")
}
