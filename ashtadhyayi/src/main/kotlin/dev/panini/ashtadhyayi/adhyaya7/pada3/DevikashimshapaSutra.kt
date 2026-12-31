package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.taddhitaJunction
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.1 देविकाशिंशपादित्यवाड्दीर्घसत्रश्रेयसामात्: दाविकमुदकम्, दाविकाकूलाः शालयः; शांशपश्चमसः; दात्यौहम्; दार्घसत्त्रम्; श्रायसम्.
 *
 * Vārttika: `VahinarasyedVacanamVartika`.
 */
object DevikashimshapaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.1", text = "देविकाशिंशपादित्यवाड्दीर्घसत्रश्रेयसामात्",
    hindiExplanation = "देविका, शिंशपा, दित्यवाह्, दीर्घसत्र, श्रेयस् के आदि अच् को वृद्धि के स्थान पर आ होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730001,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.117", "7.2.118"),
), DerivationSutra {
    private val words = listOf("देविका", "शिंशपा", "दित्यवाह्", "दित्यौह्", "दीर्घसत्र", "दीर्घसत्त्र", "श्रेयस्").map { it.toVarnas() }

    private fun target(context: DerivationState) = context.taddhitaJunction()?.takeIf { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && sutra !in context.appliedSutras }?.stem?.takeIf { stem -> words.any { stem.varnas.take(it.size) == it } }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { stem -> context.replaceTermVarna(stem.id, stem.varnas.indexOfFirst { it is Svara }, listOf(Svara.AA), sutra).let { state -> setOf("7.2.117", "7.2.118").fold(state) { now, other -> now.blockSutra(other, number) } } }, "7.3.1 puts आ where vṛddhi would come.")
}
