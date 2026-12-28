package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.83 भय्यप्रवय्ये च छन्दसि: in the Veda भी, and वी after प्र, take अय् before यत्: भय्यं किलासीत्, वत्सतरी प्रवय्या. The Kāśikā keeps
 * प्रवय्या to the feminine (stated by the speaker); otherwise प्रवेय, and in speech भेय. Its vārttika ह्रदय्या आप उपसंख्यानम् gives ह्रद the same
 * before the यत् of 4.4.110.
 */
object BhayyapravayyeCaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.83",
    text = "भय्यप्रवय्ये च छन्दसि",
    hindiExplanation = "वेद में भी तथा प्र-पूर्वक वी धातु के एकार को यत् परे अय् आदेश निपातित है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610083,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = setOf("6.4.148"),
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? {
        if (!state.context.has(DerivationalEnvironment.CHANDAS)) return null
        guneBeforeYat(state, setOf("भी", "वी"))?.let { dhatu ->
            val before = state.terms.takeWhile { it.id != dhatu.id }
            return dhatu.takeIf { if (it.upadesha == "वी") before.singleOrNull()?.upadesha == "प्र" && state.context.has(DerivationalEnvironment.STRIYAM)
                else before.isEmpty() }
        }
        return state.terms.zipWithNext().firstOrNull { (stem, affix) ->
            stem.upadesha == "ह्रद" && stem.varnas.lastOrNull() == Svara.A && affix.upadesha == "यत्" && affix.varnas.firstOrNull() == Vyanjana.YA }?.first
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.ayAdesha(term, sutra), "6.1.83: अय् for the final vowel of ${term.upadesha} before यत् in the Veda.")
    }
}
