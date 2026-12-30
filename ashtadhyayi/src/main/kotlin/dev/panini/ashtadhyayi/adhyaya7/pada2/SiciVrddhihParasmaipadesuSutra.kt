package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.1 सिचि वृद्धिः परस्मैपदेषु: the final इक् of the aṅga (1.1.3) takes vṛddhi before parasmaipada सिच्: अनैषीत्, अकार्षीत्. */
object SiciVrddhihParasmaipadesuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.1",
    text = "सिचि वृद्धिः परस्मैपदेषु",
    hindiExplanation = "परस्मैपद सिच् परे होने पर इगन्त अङ्ग को वृद्धि होती है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720001,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val ik: Set<Varna> = setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR)

    override fun matches(context: DerivationState): Boolean = "7.2.6" !in context.appliedSutras && gives(context)

    internal fun gives(context: DerivationState): Boolean {
        val locus = sicLocus(context) ?: return false
        if (alreadyVrddhi(context, locus.dhatu)) return false
        // 7.2.5: जागृ and श्वि take no vṛddhi before इट्-सिच् (अजागरीत्, अश्वयीत्).
        if ((locus.withIt || (context.allEffectiveTerms + context.droppedTerms).any { it.id == "it-agama" }) && HmyantakshanashvasaSutra.forbids(locus.dhatu)) return false
        return locus.dhatu.varnas.lastOrNull() in ik
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, dhatu.varnas.lastIndex, sutra,
            "7.2.1 gives vṛddhi to the final इक् of the aṅga before parasmaipada सिच्.")
    }
}
