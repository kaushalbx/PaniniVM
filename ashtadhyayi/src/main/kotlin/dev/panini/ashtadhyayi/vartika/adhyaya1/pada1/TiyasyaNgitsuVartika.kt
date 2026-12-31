package dev.panini.ashtadhyayi.vartika.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 1.1.36: a stem in तीय may be a sarvanāma before ङे, ङसि, ङस् and ङि: द्वितीयस्मै, द्वितीयाय; तृतीयस्मात्, तृतीयात्. The feminine (द्वितीयस्यै, द्वितीयायै) has the same option by 7.3.115. */
object TiyasyaNgitsuVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:1.1.36:tiyasya-ngitsu", text = "विभाषाप्रकरणे तीयस्य वा ङित्सु सर्वनामसंज्ञेत्युपसंख्यानम्",
    hindiExplanation = "तीय से अन्त होने वाला शब्द ङित् विभक्तियों में विकल्प से सर्वनाम होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 1, optional = true, kramaValue = 110036,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val source = SutraSource.Vartika("1.1.36", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/1/1.1.36.htm")
    private val ngit = setOf(SupAffix.NGE, SupAffix.NGASI, SupAffix.NGAS, SupAffix.NGI)
    private fun site(state: DerivationState) = state.terms.takeLast(2).takeIf { it.size == 2 && it[1].sourceSupAffix in ngit }?.first()
        ?.takeIf { it.kind == TermKind.PRATIPADIKA && it.varnas.lastOrNull() == Svara.A && it.upadesha in setOf("द्वितीय", "तृतीय") && !state.hasSamjna(it, Samjna.SARVANAMA) }
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null
    override fun apply(context: DerivationState) = DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(requireNotNull(site(context)).id, Samjna.SARVANAMA))), "$number names the stem in तीय a sarvanāma.")
    override val appliesByDefault = false
    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
