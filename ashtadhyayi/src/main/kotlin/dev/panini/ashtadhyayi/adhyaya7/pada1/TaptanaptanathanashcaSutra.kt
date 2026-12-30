package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.45 तप्तनप्तनथनाश्च: शृणोत ग्रावाणः, सुनोत; सं वरत्रा दधातन; जुजुष्टन; यदिष्ठन. */
object TaptanaptanathanashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.45", text = "तप्तनप्तनथनाश्च",
    hindiExplanation = "वेद में उस त को तप्, तनप्, तन, थन भी होते हैं।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710045,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.44", "6.4.112", "6.4.113", "6.4.111"),
), DerivationSutra {
    override val appliesByDefault = false

    /** The endings with a प् are not ṅit, so the stem before them is the strong one. */
    internal fun pit(context: DerivationState) = context.terms.last().establishedBySutras.contains("7.1.45:pit")

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LOT && context.terms.last().let { it.upadesha == "थ" && it.varnas == listOf(Vyanjana.TA, Svara.A) && "7.1.44" !in context.appliedSutras && "7.1.45" !in context.appliedSutras }

    override fun apply(context: DerivationState) = given(context, "त", true)

    private fun given(context: DerivationState, surface: String, pit: Boolean): DerivationChange {
        val state = context.replaceWholeAffix(context.terms.last().id, surface.toVarnas(), sutra, WholeAffixDesignationPolicy.Consume)
        val ending = state.terms.last()
        return DerivationChange(if (!pit) state else state.replaceTerm(ending.id, ending.copy(establishedBySutras = ending.establishedBySutras + "7.1.45:pit", itMarkers = ending.itMarkers + ItMarker.P)),
            "7.1.45 puts $surface${if (pit) "प्" else ""} for त.")
    }

    override fun applyAll(state: DerivationState) = listOf(given(state, "त", true), given(state, "तन", true), given(state, "तन", false), given(state, "थन", false),
        DerivationChange(state, "7.1.45 declined.", applied = false))
}
