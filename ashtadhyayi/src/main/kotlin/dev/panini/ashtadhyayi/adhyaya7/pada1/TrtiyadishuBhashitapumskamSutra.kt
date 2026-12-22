package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.Linga
import dev.panini.core.Vibhakti
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.74 तृतीयादिषु भाषितपुंस्कं पुंवद्गालवस्य: a neuter stem in इक् that is also used in the masculine with the same sense (`BHASHITAPUMSKA`) may,
 * before a vowel-initial ending of the third case on, be declined as the masculine, without the नुम् of 7.1.73: ग्रामण्या or ग्रामणिना ब्राह्मणकुलेन (Kāśikā).
 */
object TrtiyadishuBhashitapumskamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.74",
    text = "तृतीयादिषु भाषितपुंस्कं पुंवद्गालवस्य",
    hindiExplanation = "भाषितपुंस्क इगन्त नपुंसक शब्द तृतीया आदि अजादि विभक्तियों में गालव के मत से विकल्प से पुंवत् होता है: शुचये, शुचिने।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 1,
    optional = true,
    kramaValue = 710074,
    role = SutraRole.Vidhi,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val tritiyadi = setOf(Vibhakti.TRTIYA, Vibhakti.CHATURTHI, Vibhakti.PANCHAMI, Vibhakti.SASTHI, Vibhakti.SAPTAMI)

    private fun stem(context: DerivationState): DerivationTerm? {
        if (!HasMorphosyntax(linga = Linga.NAPUMSAKA).matches(context) || DerivationalEnvironment.BHASHITAPUMSKA !in context.effectiveContext.environments) return null
        if (context.effectiveContext.rupa.vibhakti !in tritiyadi) return null
        val affix = context.terms.last()
        if (affix.sourceSupAffix == null || affix.itProcessingPending || affix.varnas.firstOrNull() !is Svara) return null
        return context.terms.getOrNull(context.terms.size - 2)?.takeIf { it.varnas.lastOrNull() in setOf(Svara.I, Svara.U, Svara.R) && DECIDED.none { m -> m in it.establishedBySutras } }
    }

    /** The choice is still to be made, so 7.1.73 waits for it. */
    internal fun pending(context: DerivationState) = stem(context) != null

    /** The stem is declined as the masculine, so 7.1.73 does not give it नुम्. */
    internal fun masculine(term: DerivationTerm) = sutra in term.establishedBySutras

    private val DECIDED = setOf("7.1.74", "7.1.74:na")

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTerm(stem.id, stem.copy(establishedBySutras = stem.establishedBySutras + sutra)), "7.1.74 declines ${stem.surface} as the masculine.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val stem = requireNotNull(stem(state))
        return listOf(apply(state), DerivationChange(state.replaceTerm(stem.id, stem.copy(establishedBySutras = stem.establishedBySutras + "7.1.74:na")), "7.1.74 not taken: the neuter stands."))
    }
}
