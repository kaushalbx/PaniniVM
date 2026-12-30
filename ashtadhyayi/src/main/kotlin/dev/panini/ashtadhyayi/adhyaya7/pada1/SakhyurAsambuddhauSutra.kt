package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.92: after सखि a सर्वनामस्थान, but not that of address, acts as if it had ण्, so the इ takes vṛddhi (7.2.115): सखायौ, सखायः, सखायम्.
 */
object SakhyurAsambuddhauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.92",
    text = "सख्युरसम्बुद्धौ",
    hindiExplanation = "सखि के बाद सम्बुद्धि से भिन्न सर्वनामस्थान णित् के समान होता है: सखायौ, सखायम्।",
    type = SutraType.ATIDESHA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710092,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.77", "6.1.102", "6.1.107", "7.3.109"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        // Before सु 7.1.93 puts अनङ्.
        return (stem.upadesha == "सखि" || stem.compoundHeadUpadesha == "सखि") && stem.varnas.lastOrNull() == Svara.I && sup.sourceSupAffix != SupAffix.SU && context.isStrongSup(sup, notInAddress = true)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.AI), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.1.92 treats the ending as णित्, and 7.2.115 gives सखि its vṛddhi.")
    }
}
