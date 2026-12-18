package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.ganapatha.GanaPatha
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.48 कस्कादिषु च — in the words of the कस्कादि gaṇa the visarga before ku/pu becomes स् (ष् after
 * इण्, as listed): कः + कः → कस्कः, भ्रातुः + पुत्रः → भ्रातुष्पुत्रः. The gaṇa's own spelling decides;
 * a word not listed is left to the general rules.
 */
object KaskadishuCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.48",
    text = "कस्कादिषु च",
    hindiExplanation = "कस्कादि गण के शब्दों में विसर्ग को कवर्ग-पवर्ग परे सकार (इण् के बाद षकार) होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830048,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.34", "8.3.37"),
), DerivationSutra {
    private const val KASKADI = 256
    private fun target(state: DerivationState): Pair<DerivationTerm, Varna>? {
        for (index in 0 until state.terms.lastIndex) {
            val left = state.terms[index]
            val right = state.followingTerm(left) ?: continue
            if (left.varnas.lastOrNull() != Ayogavaha.VISARGA || right.varnas.first() !in kupuStops) continue
            if (state.isBlockedAtBoundary(sutra, left.id, right.id)) continue
            val tail = state.terms.drop(index + 1).flatMap { it.varnas }
            for (sibilant in listOf(Vyanjana.SA, Vyanjana.SSA)) {
                val word = (left.varnas.dropLast(1) + sibilant + tail).toDevanagari()
                if (GanaPatha.isEligibleMember(KASKADI, word)) return left to sibilant
            }
        }
        return null
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, sibilant) = requireNotNull(target(context))
        return DerivationChange(context.replaceVisarga(left, sibilant, sutra),
            "8.3.48 gives ${listOf(sibilant).toDevanagari()} for the visarga of ${left.surface} as the कस्कादि word has it.")
    }
}
