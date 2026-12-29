package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.170 जातिकालसुखादिभ्योऽनाच्छादनात् क्तोऽकृतमितप्रतिपन्नाः: सा॒र॒ङ्ग॒ज॒ग्धः, सु॒रा॒पी॒तः; but वस्त्र॑च्छन्नः (Kāśikā).
 */
object JatikalasukhadibhyoSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.170",
    text = "जातिकालसुखादिभ्योऽनाच्छादनात् क्तोऽकृतमितप्रतिपन्नाः",
    hindiExplanation = "जाति (वस्त्र को छोड़कर), काल और सुख आदि से परे, कृत, मित और प्रतिपन्न को छोड़कर, क्तान्त अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620170,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && SamasaSense.KTANTA in s.senses && (SamasaSense.JATI in s.senses || SamasaSense.KALA in s.senses || dev.panini.ganapatha.GanaPatha.isEligibleMember(186, s.first, emptySet())) && !(SamasaSense.ACCHADANA in s.senses) && s.second !in setOf("जात", "कृत", "मित", "प्रतिपन्न")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.170: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
