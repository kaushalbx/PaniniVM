package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.17 तनोतेर्विभाषा: before a झलादि सन् the अ of तन् is optionally long: तितांसति or तितंसति; but तितनिषति (Kāśikā).
 */
object TanoterVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.17",
    text = "तनोतेर्विभाषा",
    hindiExplanation = "झलादि सन् परे रहते तन् की उपधा विकल्प से दीर्घ होती है: तितांसति, तितंसति।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640017,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val hasAlternatives = true

    private fun root(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (root, san) ->
        root.sourceDhatuId == "08.0001" && root.id != "abhyasa" && san.upadesha == "सन्" && san.varnas.firstOrNull() == Vyanjana.SA && !san.itProcessingPending &&
            dev.panini.ashtadhyayi.adhyaya7.pada2.SanivantardhaSutra.decided(san) == false }?.first
        ?.takeIf { it.varnas.getOrNull(1) == Svara.A && sutra !in context.appliedSutras }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(root(state))
        return listOf(DerivationChange(state.replaceTermVarna(root.id, 1, listOf(Svara.AA), sutra), "6.4.17 lengthens the अ of तन् before सन्."),
            DerivationChange(state.retainTermVarna(root.id, 1, Svara.A, sutra), "6.4.17 is optional: तन् keeps its अ."))
    }
}
