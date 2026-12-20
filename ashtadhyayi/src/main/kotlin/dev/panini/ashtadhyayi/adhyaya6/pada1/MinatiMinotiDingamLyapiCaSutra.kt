package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.50 मीनातिमिनोतिदीङां ल्यपि च: मीञ् (क्र्यादि), डुमिञ् and दीङ् take आ, before the affix is even added, where the affix is
 * ल्यप् or one that would make their vowel एच्: प्रमाता, प्रमाय, निमाता, उपदाता (Kāśikā), and so ममौ.
 */
object MinatiMinotiDingamLyapiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.50",
    text = "मीनातिमिनोतिदीङां ल्यपि च",
    hindiExplanation = "मीञ्, डुमिञ् और दीङ् को ल्यप् तथा एच् के विषय में आकार होता है: प्रमाता, ममौ, उपदाता।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610050,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** The affix is ल्यप् or one before which the root would end in एच्. In लिट् that is णल्, थल् and the later णल्. */
    internal fun ecVishaya(context: DerivationState): Boolean {
        val rupa = context.effectiveContext.rupa
        if (context.effectiveContext.requestedSanadi.isNotEmpty()) return context.meansNic
        return when (rupa.lakara) {
            Lakara.LIT -> rupa.pada == PadaType.PARASMAIPADA && rupa.vacana == Vacana.EKAVACANA
            Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG -> true
            Lakara.LING -> context.effectiveContext.isAshirling && rupa.pada == PadaType.ATMANEPADA
            null -> context.effectiveContext.requestedKrt.any { it in krt }
            else -> false
        }
    }

    private val krt = setOf("तृच्", "तुमुँन्", "तव्यत्", "अनीयर्", "ण्वुल्", "ल्युट्", "यत्", "घञ्", "ल्यप्")

    private fun root(context: DerivationState) = context.rootForAdesha("09.0004", "05.0004", "04.0029")
        ?.takeIf { sutra !in context.appliedSutras && it.varnas.lastOrNull() != Svara.AA && ecVishaya(context) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra), "6.1.50 gives ${root.surface} a final आ.")
    }
}
