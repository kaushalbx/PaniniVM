package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.ashtadhyayi.adhyaya7.pada4.nearestUpasarga
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.36 अपस्पृधेथामानृचुरानृहुश्चिच्युषेतित्याजश्राताःश्रितमाशीराशीर्ताः: Vedic forms taught ready-made: अपस्पृधेथाम्, आनृचुः, आनृहुः, चिच्युषे, तित्याज, श्राताः, श्रितम्, आशीः, आशीर्तः. */
object ApasprdhethamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.36", text = "अपस्पृधेथामानृचुरानृहुश्चिच्युषेतित्याजश्राताःश्रितमाशीराशीर्ताः",
    hindiExplanation = "वेद में अपस्पृधेथाम्, आनृचुः, आनृहुः, चिच्युषे, तित्याज, श्राताः, श्रितम्, आशीः, आशीर्तः निपातित हैं।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610036,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.8", "7.2.35", "8.2.43", "6.1.45"),
), DerivationSutra {
    override val appliesByDefault = false

    /** What stands for the root in the word that is meant. */
    private fun forms(context: DerivationState): List<String> {
        val root = context.rootForAdesha("01.0003", "01.0232", "01.0841", "01.1108", "09.0003") ?: return emptyList()
        val rupa = context.effectiveContext.rupa
        val last = context.terms.last()
        return when (root.sourceDhatuId) {
            "01.0003" -> listOf("पस्पृध्").takeIf { rupa.lakara == Lakara.LANG && rupa.purusha == Purusha.MADHYAMA && rupa.vacana == Vacana.DVIVACANA }
            "01.0232" -> listOf("ऋच्").takeIf { rupa.lakara == Lakara.LIT && rupa.vacana == Vacana.BAHUVACANA && rupa.purusha == Purusha.PRATHAMA }
            "01.0841" -> listOf("ऋह्").takeIf { rupa.lakara == Lakara.LIT && rupa.vacana == Vacana.BAHUVACANA && rupa.purusha == Purusha.PRATHAMA }
            "01.1108" -> listOf("च्यु").takeIf { rupa.lakara == Lakara.LIT && rupa.vacana == Vacana.EKAVACANA && rupa.purusha == Purusha.MADHYAMA }
            else -> when {
                nearestUpasarga(context) == "आङ्" -> listOf("शीर्").takeIf { last.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KVIP) }
                else -> listOf("श्रा", "श्रि").takeIf { last.matchesAffix(KrtAffix.KTA) }
            }
        }.orEmpty()
    }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && sutra !in context.appliedSutras && forms(context).isNotEmpty()

    override fun apply(context: DerivationState) = change(context, forms(context).first())

    private fun change(context: DerivationState, form: String): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU }
        // चिच्युषे: the abhyāsa has इ, and there is no इट्.
        if (form == "च्यु") return DerivationChange(context.replaceTerm(root.id, root.copy(itStatus = ItStatus.ANIT)).let { state -> state.copy(terms = state.terms.flatMap { term ->
            if (term.id == root.id) listOf(DerivationTerm("abhyasa", "चि", TermKind.DHATU, upadesha = root.upadesha, createdBySutra = sutra), term) else listOf(term) }) }, "6.1.36 doubles च्यु with इ.")
        val made = context.replaceRootWithForm(requireNotNull(context.terms.firstOrNull { it.kind == TermKind.DHATU }), form, ItStatus.ANIT, sutra)
        return DerivationChange(made, "6.1.36 gives the root the Vedic form $form.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> = forms(state).map { change(state, it) } + DerivationChange(state, "6.1.36 declined.", applied = false)
}
