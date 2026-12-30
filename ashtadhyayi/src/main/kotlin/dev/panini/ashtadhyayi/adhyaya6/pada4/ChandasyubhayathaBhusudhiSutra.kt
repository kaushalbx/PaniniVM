package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.86 छन्दस्युभयथा: विभ्वम्, विभुवम्; सुध्यः, सुधियः. */
object ChandasyubhayathaBhusudhiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.86", text = "छन्दस्युभयथा",
    hindiExplanation = "वेद में भू, सुधी को यण् और इयङ्, उवङ् दोनों होते हैं।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640086,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.77"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.dhatuStemBeforeAc()?.first?.takeIf { NaBhuSudhiyohSutra.forbids(it) && it.varnas.last() is Svara }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && "6.4.77" !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(if (it.varnas.last() == Svara.II) Vyanjana.YA else Vyanjana.VA), sutra) }, "6.4.86 gives यण् here in the Veda.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.86 declined.", applied = false))
}
