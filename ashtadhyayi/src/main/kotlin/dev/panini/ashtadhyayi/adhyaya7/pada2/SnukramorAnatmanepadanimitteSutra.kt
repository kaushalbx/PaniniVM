package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.PadaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.36 स्नुक्रमोरनात्मनेपदनिमित्ते: स्नु and क्रम् take इट् only where they do not bring about the ātmanepada (Kāśikā:
 * नियमार्थमिदम्). In the passive they do (1.3.13), so the इट् goes: प्रक्रंस्यते, प्रस्नोष्यते, क्रन्ता; in the active it stays:
 * प्रक्रमिता, प्रस्नविता. [forbids] is read by 7.2.35.
 */
object SnukramorAnatmanepadanimitteSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.36",
    text = "स्नुक्रमोरनात्मनेपदनिमित्ते",
    hindiExplanation = "स्नु और क्रम् से इट् तभी होता है जब वे आत्मनेपद के निमित्त न हों: कर्मवाच्य में क्रंस्यते।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720036,
    role = SutraRole.Niyama,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val roots = setOf("02.0033", "01.0545")

    /** स्नु or क्रम् in a derivation whose ātmanepada it causes: the passive or भाव (1.3.13). */
    fun forbids(context: DerivationState): Boolean =
        context.effectiveContext.requestedSanadi.isEmpty() &&
            context.effectiveContext.rupa.prayoga in setOf(dev.panini.core.Prayoga.KARMANI, dev.panini.core.Prayoga.BHAVE) &&
            context.effectiveContext.rupa.pada == PadaType.ATMANEPADA &&
            context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId in roots }

    /**
     * क्रमेस्तु कर्तर्यात्मनेपदविषयादसत्यात्मनेपदे कृति प्रतिषेधः (vārttika): where क्रम् would have the ātmanepada, a kṛt of the agent has no इट् either:
     * प्रक्रन्तृ, उपक्रन्तृ, one who begins (1.3.42).
     */
    fun forbidsKrt(context: DerivationState, ending: dev.panini.derivation.DerivationTerm): Boolean = dev.panini.ashtadhyayi.vartika.VartikaSetting.on && 
        ending.upadesha in setOf("तृच्", "तृन्") && context.context.has(dev.panini.derivation.DerivationalEnvironment.ADIKARMAN) && context.terms.any { it.sourceDhatuId == "01.0545" } &&
        (context.context.krtWords?.upasargas?.singleOrNull() in setOf("प्र", "उप") || context.terms.any { it.upadesha in setOf("प्र", "उप") })

    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.36 withholds इट्.", applied = false)
}
