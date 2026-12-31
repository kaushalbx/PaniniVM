package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.20 अनुशतिकादीनां च: both members take vṛddhi: सार्वभौम, आधिदैविक, पारलौकिक. This gives the later member its own; 7.2.117 and 7.2.118 give the first. */
object AnushatikadinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.20", text = "अनुशतिकादीनां च",
    hindiExplanation = "अनुशतिकादि के पूर्वपद और उत्तरपद दोनों के आदि अच् को वृद्धि होती है।",
    type = SutraType.NITYA, chapter = 7, pada = 3, optional = false, kramaValue = 730020,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val firstMembers = listOf("शत", "सुख", "अङ्गार", "अनु", "असि", "अधि", "अभि", "कुरु", "उदक", "इह", "पर", "सर्व", "सूत्र", "प्र", "चतुर्", "पुष्कर", "वध्").map { it.toVarnas() }

    private fun laterVowel(stem: DerivationTerm): Int? = firstMembers.firstOrNull { stem.varnas.take(it.size) == it }?.let { first ->
        (first.size until stem.varnas.size).firstOrNull { stem.varnas[it] is Svara }?.takeIf {
            Varnamala.getVrddhi(stem.varnas[it] as Svara) != listOf(stem.varnas[it]) }
    }

    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && it.stem.inGana(246) && sutra !in it.stem.establishedBySutras &&
        sutra !in state.appliedSutras && laterVowel(it.stem) != null }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(run {
            val index = requireNotNull(laterVowel(at.stem))
            context.replaceTermVarna(at.stem.id, index, requireNotNull(Varnamala.getVrddhi(at.stem.varnas[index] as Svara)), sutra)
        }, "7.3.20 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
