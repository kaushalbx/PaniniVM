package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.7 तुजादीनां दीर्घोऽभ्यासस्य: in the Veda the abhyāsa of तुज् and the like is long before some affixes: दाधार, तूताव, मामहे; अजूगुपतम्. */
object TujadinamDirghobhyasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.7", text = "तुजादीनां दीर्घोऽभ्यासस्य",
    hindiExplanation = "वेद में तुज् आदि के अभ्यास को दीर्घ होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610007,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.4.59"),
), DerivationSutra {
    private val roots = setOf("01.0277", "01.0461", "01.0831", "01.1047", "01.1115", "02.0029")
    private val long = mapOf<Varna, Varna>(Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU)

    private fun abhyasa(context: DerivationState) = context.terms.firstOrNull { it.id == "abhyasa" && it.varnas.lastOrNull() in long }?.takeIf {
        (context.effectiveContext.rupa.lakara == Lakara.LIT || "3.1.50" in context.appliedSutras /* अजूगुपतम् */) && it.varnas.count { sound -> sound is Vyanjana } == 1 &&
            context.terms.any { root -> root.kind == TermKind.DHATU && root.id != "abhyasa" && root.sourceDhatuId in roots } }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && abhyasa(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(abhyasa(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(long.getValue(it.varnas.last())), sutra) }, "6.1.7 lengthens the abhyāsa in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.7 declined.", applied = false))
}
