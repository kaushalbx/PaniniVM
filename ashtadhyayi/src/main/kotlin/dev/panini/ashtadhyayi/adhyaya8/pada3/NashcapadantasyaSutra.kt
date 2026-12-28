package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.settledTogether
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.firstVarnaAfterTerm
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.24: naścāpadāntasya jhali.
 * Non-word-final 'n' and 'm' become Anusvāra when followed by a jhal sound.
 */
object NashcapadantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.24",
    text = "नश्चापदान्तस्य झलि",
    hindiExplanation = "अपदान्त 'न' और 'म' के स्थान पर अनुस्वार होता है यदि बाद में झल् वर्ण हो।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830024,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        return target(context) != null
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (termIndex, localIndex) = requireNotNull(target(context))
        val targetTerm = context.terms[termIndex]
        val source = targetTerm.varnas[localIndex]
        val replacement = listOf(Ayogavaha.ANUSVARA)

        return DerivationChange(
            state = context.replaceTermVarna(
                targetTerm.id, localIndex, replacement, sutra,
            ),
            explanation = "8.3.24: Internal $source became Anusvāra before jhal."
        )
    }

    private fun target(context: DerivationState): Pair<Int, Int>? {
        // A retained grammatical affix is not a pada boundary. Only unfinished
        // it-processing prevents inspection of its operative phonemes.
        if (context.terms.any { it.itProcessingPending || it.itDesignations.isNotEmpty() ||
                it.deferredItDesignations.isNotEmpty() }) return null
        context.terms.forEachIndexed { termIndex, term ->
            term.varnas.forEachIndexed { index, varna ->
                // The ञ् of रञ्ज् is a न् that 8.4.40 changed; once 8.2.30 has made its ज् a guttural it is the न् of this rule: रङ्क्ता.
                val changedNa = varna == Vyanjana.NYA && term.varnas.getOrNull(index + 1) in setOf(Vyanjana.KA, Vyanjana.GA)
                if (varna in setOf(Vyanjana.NA, Vyanjana.MA) || changedNa) {
                    val padaFinal = context.isPadaFinalVarna(term, index)
                    val next = term.varnas.getOrNull(index + 1)
                        ?: context.firstVarnaAfterTerm(term.id)
                    // ठन्कनौ, given finished, has its न्.
                    if (!padaFinal && next != null && !(index < term.varnas.lastIndex && context.settledTogether(term, index, index + 1)) && Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.JHAL, next)) {
                        return termIndex to index
                    }
                }
            }
        }
        return null
    }
}
