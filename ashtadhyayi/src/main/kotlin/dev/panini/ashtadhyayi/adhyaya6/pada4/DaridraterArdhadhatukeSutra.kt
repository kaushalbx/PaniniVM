package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * दरिद्रातेरार्धधातुके लोपो वक्तव्यः and अद्यतन्यां वा, vārttikas in the Kāśikā on 6.4.114: अदरिद्रीत् or अदरिद्रासीत्; दरिद्र्यात्.
 * Before an इट् 6.4.64 already drops the आ (दरिद्रिता).
 */
object DaridraterArdhadhatukeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.114-v1",
    text = "दरिद्रातेरार्धधातुके लोपो वक्तव्यः",
    hindiExplanation = "आर्धधातुक परे दरिद्रा के आ का लोप होता है, लुङ् में विकल्प से: दरिद्र्यात्, अदरिद्रीत्/अदरिद्रासीत्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640114,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val hasAlternatives = true

    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.sourceDhatuId == "02.0068" && it.varnas.lastOrNull() == Svara.AA }
        val next = context.terms.getOrNull(index + 1) ?: return null
        if (index < 0 || next.itProcessingPending || sutra in context.appliedSutras || "7.2.73" in context.appliedSutras || "6.4.64" in context.appliedSutras || "7.2.35" in context.appliedSutras) return null
        return context.terms[index].takeIf { context.effectiveContext.isAshirling && next.id == "yasut" || next.upadesha == "सिँच्" || next.upadesha == "यक्" || // दरिद्र्यते
            // Not before ण्वुल् and ल्युट् (दरिद्रायक, दरिद्राण); दरिद्रणीय, प्रदरिद्र्य.
            next.matchesAnyAffix(dev.panini.core.KrtAffix.ANIYAR, dev.panini.core.KrtAffix.LYAP, dev.panini.core.KrtAffix.YAT, dev.panini.core.KrtAffix.GHAN) || next.upadesha == "अच्" || next.matchesAffix(SanadiAffix.NIC) } // दरिद्रयति
    }

    override fun matches(context: DerivationState) = dev.panini.ashtadhyayi.vartika.VartikaSetting.on && root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra), "The vārttika drops the आ of दरिद्रा before an ārdhadhātuka affix.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> = if (state.effectiveContext.isAshirling || state.terms.none { it.upadesha == "सिँच्" }) listOf(apply(state))
        else listOf(apply(state), requireNotNull(root(state)).let { DerivationChange(state.retainTermVarna(it.id, it.varnas.lastIndex, Svara.AA, sutra), "अद्यतन्यां वा: in लुङ् the आ may stay.") })
}
