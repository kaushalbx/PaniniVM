package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.54 शमिता यज्ञे: शृतं हविः शमितः; elsewhere शमयितः. */
object ShamitaYajneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.54", text = "शमिता यज्ञे",
    hindiExplanation = "यज्ञकर्म में तृच् परे शमि के णि का लोप होकर शमिता होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640054,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "6.1.77", "6.1.78", "6.1.101"),
), DerivationSutra {
    private fun site(context: DerivationState): DerivationTerm? {
        val at = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        if (at < 1 || context.terms.last().upadesha != "तृच्" || context.terms.getOrNull(at + 1)?.id != "it-agama") return null
        return context.terms[at].takeIf { context.terms[at - 1].varnas.let { v -> v.first() == "शम्".toVarnas().first() && v.last() == "शम्".toVarnas().last() } }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null && context.says(DerivationalEnvironment.YAJNAKARMA)

    override fun apply(context: DerivationState) = DerivationChange(context.removeTerm(requireNotNull(site(context)).id, sutra), "6.4.54 drops णि before the इट् of तृच्.")
}
