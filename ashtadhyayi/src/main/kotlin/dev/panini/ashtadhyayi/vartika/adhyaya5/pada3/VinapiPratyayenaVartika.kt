package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 5.3.83: दत्त, or देव, of one named देवदत्त, with no affix at all. */
object VinapiPratyayenaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:5.3.83:vinapi-pratyayena", text = "विनापि प्रत्ययेन पूर्वोत्तरपदयोर्विभाषा लोपो वक्तव्यः",
    hindiExplanation = "प्रत्यय के बिना भी दत्त से अन्त होने वाले नाम के पूर्वपद या उत्तरपद का विकल्प से लोप होता है: दत्त, देव।",
    type = SutraType.VIBHASHA, chapter = 5, pada = 3, kramaValue = 530083, optional = true,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, stage = SutraStage.PRATYAYA_SELECTION,
), DerivationSutra {
    override val source = SutraSource.Vartika("5.3.83", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/5/5.3.83.htm")
    override val appliesByDefault = false

    private val datta = "दत्त".toVarnas()

    private fun stem(state: DerivationState) = state.terms.singleOrNull()?.takeIf { it.kind == TermKind.PRATIPADIKA && state.context.requestedMeaning == DerivationalMeaning.ANUKAMPA &&
        state.says(DerivationalEnvironment.MANUSHYA_NAMAN) && it.varnas.size > datta.size && it.endsWith("दत्त") }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = without(context, first = true)

    override fun applyAll(state: DerivationState) = listOf(apply(state), without(state, first = false), DerivationChange(state, "$number declined.", applied = false))

    private fun without(state: DerivationState, first: Boolean) = requireNotNull(stem(state)).let { stem ->
        val before = stem.varnas.size - datta.size
        val left = if (first) state.deleteTermVarnas(stem.id, 0, before, sutra) else state.deleteTermVarnas(stem.id, before, datta.size, sutra)
        DerivationChange(left.copy(context = left.context.copy(requestedMeaning = null)), "$text: of ${stem.surface} the ${if (first) "later" else "earlier"} member stays.") }
}
