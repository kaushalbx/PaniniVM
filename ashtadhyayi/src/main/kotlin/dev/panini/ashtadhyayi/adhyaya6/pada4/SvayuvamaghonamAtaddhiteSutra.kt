package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada1.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.133: the व् of श्वन्, युवन् and मघवन् becomes उ when they are भ; the अ after it goes (6.1.108), and in युवन् and मघवन् the उ joins the vowel before it: शुना, यूना, मघोना.
 */
object SvayuvamaghonamAtaddhiteSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.133",
    text = "श्वयुवमघोनामतद्धिते",
    hindiExplanation = "तद्धित से भिन्न प्रत्यय परे भसंज्ञक श्वन्, युवन् और मघवन् को सम्प्रसारण होता है: शुना, यूना, मघोना।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640133,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    /** The stems it names; 6.4.134 and 6.4.136 leave them to it. */
    internal val stems = setOf("श्वन्", "युवन्", "मघवन्")

    private val van = listOf(Vyanjana.VA, Svara.A, Vyanjana.NA)

    /** शुनी, मघोनी. */
    private fun isFeminineI(affix: DerivationTerm) = affix.upadesha in setOf("ङीप्", "ङीष्") && affix.varnas == listOf(Svara.II)

    private fun target(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? = context.stemBeforeSup()
        ?: context.terms.takeIf { it.size > 1 && isFeminineI(it.last()) }?.let { it[it.lastIndex - 1] to it.last() }

    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = target(context) ?: return false
        return stem.upadesha in stems && stem.varnas.takeLast(3) == van && (isWeakVowelSup(sup) || isFeminineI(sup)) && sup.upadesha != "शि"
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(target(context))
        val before = stem.varnas[stem.varnas.size - 4]
        val state = when (before) {
            // 6.1.101 joins the उ of युवन् to it, and 6.1.87 the अ of मघवन्.
            Svara.U -> context.replaceTermVarnaRange(stem.id, stem.varnas.size - 4, 3, listOf(Svara.UU), emptyMap(), sutra)
            Svara.A -> context.replaceTermVarnaRange(stem.id, stem.varnas.size - 4, 3, listOf(Svara.O), emptyMap(), sutra)
            else -> context.replaceTermVarnaRange(stem.id, stem.varnas.size - 3, 2, listOf(Svara.U), emptyMap(), sutra)
        }
        return DerivationChange(state.copy(stage = DerivationStage.ANGAKARYA), "6.4.133 turns the व् of ${stem.upadesha} into उ before a vowel, with 6.1.108 and the joining of the vowels.")
    }
}
