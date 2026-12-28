package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.3.110 संख्याविसायपूर्वस्याह्नस्याहन्नन्यतरस्यां ङौ: in the locative singular the अह्न after a numeral, वि or साय is optionally अहन्: द्व्यह्नि, द्व्यहनि (6.4.136),
 * beside द्व्यह्ने; so व्यह्न and सायाह्न. Not पूर्वाह्णे, अपराह्णे.
 */
object SankhyaVisayaPurvasyaAhnasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.110",
    text = "संख्याविसायपूर्वस्याह्नस्याहन्नन्यतरस्यां ङौ",
    hindiExplanation = "संख्या, वि और साय के बाद अह्न को ङि परे विकल्प से अहन् होता है।",
    type = SutraType.ANYATARASYAM,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630110,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val stems = setOf("द्व्यह्न", "त्र्यह्न", "चतुरह्न", "पञ्चाह्न", "षडह्न", "सप्ताह्न", "नवाह्न", "दशाह्न", "व्यह्न", "सायाह्न")

    private fun stem(state: DerivationState) = state.terms.getOrNull(state.terms.size - 2)?.takeIf {
        it.kind == TermKind.PRATIPADIKA && it.surface in stems && state.terms.last().id == "sup-ngi" && sutra !in state.appliedSutras }

    // द्व्यह्ने is the form of every other stem in अ; the speaker may ask for the rest.
    override val appliesByDefault = false
    override fun matches(context: DerivationState) = stem(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(stem(state))
        return listOf(DerivationChange(state.replaceTermVarnaRange(stem.id, stem.varnas.size - 3, 3, listOf(Vyanjana.HA, Svara.A, Vyanjana.NA), emptyMap(), sutra), "6.3.110 gives अहन् for अह्न before ङि."),
            DerivationChange(state, "6.3.110 declined.", applied = false))
    }
}
