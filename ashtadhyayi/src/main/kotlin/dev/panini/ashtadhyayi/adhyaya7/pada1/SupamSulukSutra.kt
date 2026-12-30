package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.39 सुपां सुलुक्पूर्वसवर्णाऽऽच्छेयाडाड्यायाजालः: पन्थाः (पन्थानः); चर्मन् (चर्मणि); धीती, मती (मत्या); द्वा यन्तारा (यन्तारौ); न ताद् ब्राह्मणाद् निन्दामि (तान्); न युष्मे (यूयम्); उरुया, धृष्णुया; नाभा (नाभौ); अनुष्ट्या (अनुष्टुभा); साधुया (साधु); वसन्ता यजेत (वसन्ते). */
object SupamSulukSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.39", text = "सुपां सुलुक्पूर्वसवर्णाऽऽच्छेयाडाड्यायाजालः",
    hindiExplanation = "वेद में सुप् के स्थान पर सु, लुक्, पूर्वसवर्ण, आ, आत्, शे, या, डा, ड्या, याच्, आल् होते हैं।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710039,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.8", "6.4.11", "6.4.134", "6.1.77", "6.1.87", "6.1.88", "6.1.102", "6.1.104", "7.1.14", "7.1.15", "7.1.17", "7.1.28", "7.1.30", "7.2.86", "7.2.89", "7.2.90", "7.2.93", "7.3.110", "7.3.111", "7.3.112", "7.3.116", "7.3.119", "7.3.120", "6.1.103", "7.1.12"),
), DerivationSutra {
    override val appliesByDefault = false

    /** What stands for the ending, and whether the last vowel of the stem and what follows it go before it (डित्, 6.4.143). */
    private data class Adesha(val name: String, val varnas: List<Varna>, val ti: Boolean = false)

    private fun adesha(context: DerivationState): Adesha? {
        val (stem, sup) = context.stemBeforeSup() ?: return null
        val last = stem.varnas.lastOrNull()
        val feminine = context.effectiveContext.rupa.linga == Linga.STRI
        return when (sup.sourceSupAffix) {
            SupAffix.JAS -> if (stem.upadesha in setOf("युष्मद्", "अस्मद्")) Adesha("शे", listOf(Svara.E), ti = true) else null
            SupAffix.AU, SupAffix.AUT -> if (feminine || context.effectiveContext.rupa.linga == Linga.NAPUMSAKA) null else if (last == Svara.R || last == Svara.A) Adesha("आ", listOf(Svara.AA)) else null
            SupAffix.SAS -> if (stem.upadesha == "ब्राह्मण" || stem.upadesha == "तद्") Adesha("आत्", listOf(Svara.AA, Vyanjana.TA)) else null
            SupAffix.TA -> when {
                last == Svara.I && feminine -> Adesha("पूर्वसवर्ण", listOf(Svara.II))
                stem.upadesha in setOf("उरु", "धृष्णु") -> Adesha("या", listOf(Vyanjana.YA, Svara.AA))
                stem.upadesha == "अनुष्टुभ्" -> Adesha("ड्या", listOf(Vyanjana.YA, Svara.AA), ti = true)
                else -> null
            }
            SupAffix.NGI -> when {
                last == Vyanjana.NA -> Adesha("लुक्", emptyList())
                stem.upadesha == "नाभि" -> Adesha("डा", listOf(Svara.AA), ti = true)
                stem.upadesha == "वसन्त" -> Adesha("आल्", listOf(Svara.AA))
                else -> null
            }
            SupAffix.SU, SupAffix.AM -> if (stem.upadesha == "साधु" && context.effectiveContext.rupa.linga == Linga.NAPUMSAKA) Adesha("याच्", listOf(Vyanjana.YA, Svara.AA)) else null
            else -> null
        }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && "7.3.119" !in context.appliedSutras && adesha(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val given = requireNotNull(adesha(context))
        val stem = requireNotNull(context.stemBeforeSup()).first
        val from = stem.varnas.indexOfLast { it is Svara }
        val ready = if (given.ti) context.deleteTermVarnas(stem.id, from, stem.varnas.size - from, sutra) else context
        return DerivationChange(ready.replaceWholeAffix(ready.terms.last().id, given.varnas, sutra, WholeAffixDesignationPolicy.Consume), "7.1.39 puts ${given.name} for the ending in the Veda.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.39 declined.", applied = false))
}
