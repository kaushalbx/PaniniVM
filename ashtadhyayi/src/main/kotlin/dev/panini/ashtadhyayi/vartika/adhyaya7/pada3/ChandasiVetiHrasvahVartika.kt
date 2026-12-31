package dev.panini.ashtadhyayi.vartika.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/**
 * Vārttikas on 7.3.107, for the Veda: the words for mother with ड, ल or क may be shortened in address (छन्दसि वेति वक्तव्यम्: अम्बाड, अम्बाल, अम्बिक, beside अम्बाडे …), and so
 * may a word in तल्, in address and before ङि (तलो ह्रस्वो वा ङिसंबुद्ध्योः: हे देवत; देवते भक्तिः, beside देवतायाम्).
 */
object ChandasiVetiHrasvahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.3.107:chandasi-va", text = "छन्दसि वेति वक्तव्यम्",
    hindiExplanation = "वेद में सम्बोधन में अम्बाडा आदि को, और सम्बोधन तथा ङि में तल्-अन्त को विकल्प से ह्रस्व होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730107,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.68", "7.3.106", "7.3.113", "7.3.116"),
), DerivationSutra {
    override val source = SutraSource.Vartika("7.3.107", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.3.107.htm")
    override val appliesByDefault = false
    private val mothers = setOf("अम्बाडा", "अम्बाला", "अम्बिका")
    private fun site(state: DerivationState): DerivationTerm? {
        if (!state.says(DerivationalEnvironment.CHANDAS)) return null
        val (stem, sup) = state.terms.takeLast(2).takeIf { it.size == 2 } ?: return null
        if (stem.varnas.lastOrNull() != Svara.AA) return null
        val address = state.samjnas.any { it.targetId == sup.id && it.samjna == Samjna.SAMBUDDHI }
        val tal = stem.upadesha == "देवता" || "तल्" in stem.sourceSuffixUpadeshas
        return stem.takeIf { address && (tal || stem.upadesha in mothers) || tal && sup.sourceSupAffix == dev.panini.core.SupAffix.NGI }
    }
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null
    override fun apply(context: DerivationState) = requireNotNull(site(context)).let {
        DerivationChange(context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.A), sutra).copy(stage = DerivationStage.ANGAKARYA), "$text: the last vowel of ${it.surface} is short.") }
    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
