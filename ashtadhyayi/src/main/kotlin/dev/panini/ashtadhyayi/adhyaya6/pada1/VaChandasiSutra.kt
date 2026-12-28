package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.106 वा छन्दसि: in the Veda the prohibition of 6.1.105 is optional: मारुतीश्चतस्रः पिण्डीः beside मारुत्यः पिण्ड्यः, वाराही उपानही beside
 * वाराह्यौ उपानह्यौ.
 */
object VaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.106",
    text = "वा छन्दसि",
    hindiExplanation = "वेद में दीर्घ से जस् या इच् परे होने पर पूर्वसवर्ण दीर्घ का निषेध विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610106,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.UNSPECIFIED,
    priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.105"),
), DerivationSutra {
    private fun target(state: DerivationState) = if (!state.context.has(DerivationalEnvironment.CHANDAS)) null
        else DirghajJasiCaSutra.target(state)

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (stem, suffix) = requireNotNull(target(state))
        return listOf(
            DerivationChange(state.blockAtBoundary("6.1.105", stem.id, suffix.id, sutra),
                "6.1.106 sets the prohibition of 6.1.105 aside in the Veda, so 6.1.102 acts."),
            DerivationChange(state, "6.1.106 declined: 6.1.105 forbids as in speech.", applied = false))
    }
}
