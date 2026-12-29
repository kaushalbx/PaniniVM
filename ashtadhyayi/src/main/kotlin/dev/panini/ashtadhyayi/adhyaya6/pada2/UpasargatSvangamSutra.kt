package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.177 उपसर्गात् स्वाङ्गं ध्रुवमपर्शु: प्र॒पृ॒ष्ठः, प्रो॒द॒रः; but उद्बा॑हुः क्रोशति (Kāśikā).
 */
object UpasargatSvangamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.177",
    text = "उपसर्गात् स्वाङ्गं ध्रुवमपर्शु",
    hindiExplanation = "उपसर्ग से परे सदा एक रूप रहने वाला स्वाङ्ग, पर्शु को छोड़कर, अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620177,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first in SamasaSvara.upasargas && SamasaSense.SVANGA in s.senses && SamasaSense.DHRUVA in s.senses && s.second != "पर्शु"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.177: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
