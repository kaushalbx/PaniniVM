package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.117 छन्दस्युभयथा: वर्धन्तु त्वा सुष्टुतयः (वर्धयन्तु): the ending is ārdhadhātuka, so there is no शप् and णि goes by 6.4.51; विशृण्विरे, इम इन्द्राय सुन्विरे: लिट् is sārvadhātuka and takes श्नु. */
object ChandasyubhayathaSarvadhatukaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.117", text = "छन्दस्युभयथा",
    hindiExplanation = "वेद में तिङ्, शित् आदि सार्वधातुक और आर्धधातुक दोनों होते हैं।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 4, optional = true, kramaValue = 340117,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DHATU, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.8", "7.3.84", "6.1.77", "6.1.78", "6.1.97"),
), DerivationSutra {
    override val appliesByDefault = false

    /** वर्धन्तु: णि and शप् of वृध् before अन्तु. */
    private fun ni(context: DerivationState) = context.terms.takeIf { context.effectiveContext.rupa.lakara == Lakara.LOT && context.verbalRoot()?.sourceDhatuId == "01.0863" &&
        it.last().upadesha == "झि" }?.firstOrNull { it.matchesAffix(SanadiAffix.NIC) && it.varnas == listOf(Svara.I) }
        ?.takeIf { ni -> context.verbalRoot()?.varnas == "वर्ध्".toVarnas() && context.terms.getOrNull(context.terms.indexOf(ni) + 1)?.let { it.upadesha == "शप्" && it.varnas == listOf(Svara.A) } == true }

    /** सुन्विरे, शृण्विरे: the लिट् before the root is doubled. */
    private fun lit(context: DerivationState) = context.verbalRoot()?.takeIf { context.effectiveContext.rupa.lakara == Lakara.LIT && it.sourceDhatuId in setOf("05.0001", "01.1092") && context.terms.size == 2 &&
        dev.panini.ashtadhyayi.adhyaya6.pada1.LitiDhatorAnabhyasasyaSutra.doubles(context) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && (ni(context) != null || lit(context) != null)

    override fun apply(context: DerivationState): DerivationChange {
        ni(context)?.let { ni -> return DerivationChange(context.removeTerm(context.terms[context.terms.indexOf(ni) + 1].id, sutra).removeTerm(ni.id, "6.4.51"), "3.4.117: the ending is ārdhadhātuka here, so there is no शप् and णि goes by 6.4.51.") }
        val root = requireNotNull(lit(context))
        val ready = if (root.varnas == "श्रु".toVarnas()) context.replaceTermVarnaRange(root.id, 0, 3, "शृ".toVarnas(), emptyMap(), "3.1.74") else context
        val shnu = DerivationTerm("shnu", "नु", TermKind.PRATYAYA, upadesha = "श्नु", createdBySutra = sutra)
        return DerivationChange(ready.copy(terms = listOf(ready.terms.first(), shnu) + ready.terms.drop(1)), "3.4.117: लिट् is sārvadhātuka here, so श्नु comes and the root is not doubled.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "3.4.117 declined.", applied = false))
}
