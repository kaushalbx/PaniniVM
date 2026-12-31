package dev.panini.ashtadhyayi.vartika.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.4.24: रजयति मृगान्, he makes the deer play; रञ्जयति वस्त्राणि. */
object RanjerNauMrgaramaneVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.4.24:ranjer-nau", text = "रञ्जेर्णौ मृगरमण उपसंख्यानम्",
    hindiExplanation = "मृगों को रमाने के अर्थ में णि परे रञ्ज् के न् का लोप होता है: रजयति।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, kramaValue = 640024, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = setOf("7.2.116"),
), DerivationSutra {
    override val source = SutraSource.Vartika("6.4.24", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.4.24.htm")

    private fun root(state: DerivationState) = if (!state.says(DerivationalEnvironment.MRGARAMANA) || sutra in state.appliedSutras) null
        else state.terms.zipWithNext().firstOrNull { (root, affix) -> root.sourceDhatuId in setOf("01.1154", "04.0063") && affix.upadesha == "णिच्" && root.varnas.size == 4 }?.first

    override fun matches(context: DerivationState) = root(context) != null

    /** The root is मित् here, so its vowel stays short (6.4.92): 7.2.116 leaves it. */
    override fun apply(context: DerivationState) = requireNotNull(root(context)).let { root ->
        DerivationChange(context.deleteTermVarnas(root.id, root.varnas.size - 2, 1, sutra), "$text: ${root.surface} loses its nasal before णि.") }
}
