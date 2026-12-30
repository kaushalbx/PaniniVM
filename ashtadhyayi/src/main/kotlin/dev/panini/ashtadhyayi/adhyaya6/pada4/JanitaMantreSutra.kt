package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.53 जनिता मन्त्रे: यो नः पिता जनिता; elsewhere जनयिता. */
object JanitaMantreSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.53", text = "जनिता मन्त्रे",
    hindiExplanation = "मन्त्र में तृच् परे जनि के णि का लोप होकर जनिता होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640053,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "6.1.77", "6.1.78", "6.1.101"),
), DerivationSutra {
    private fun site(context: DerivationState): DerivationTerm? {
        val at = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        if (at < 1 || context.terms.last().upadesha != "तृच्" || context.terms.getOrNull(at + 1)?.id != "it-agama") return null
        return context.terms[at].takeIf { context.terms[at - 1].varnas.let { v -> v.first() == "जन्".toVarnas().first() && v.last() == "जन्".toVarnas().last() } }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null && context.says(DerivationalEnvironment.MANTRA)

    override fun apply(context: DerivationState) = DerivationChange(context.removeTerm(requireNotNull(site(context)).id, sutra), "6.4.53 drops णि before the इट् of तृच्.")
}
