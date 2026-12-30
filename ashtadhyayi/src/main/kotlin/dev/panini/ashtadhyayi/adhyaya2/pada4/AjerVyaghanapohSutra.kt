package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 2.4.56 अजेर्व्यघञपोः: in the ārdhadhātuka अज् is replaced by वी, save before घञ् and अप् (समाजः, समजः) and, by a
 * vārttika, क्यप्. The Kāśikā: वलादावार्धधातुके विकल्प इष्यते, so before a valādi affix either stands: प्रवेता, प्राजिता.
 */
object AjerVyaghanapohSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.56",
    text = "अजेर्व्यघञपोः",
    hindiExplanation = "घञ् और अप् से भिन्न आर्धधातुक में अज् को वी आदेश होता है; वलादि में विकल्प से: विवाय, वेता, अजिता।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = true,
    kramaValue = 240056,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** The root that keeps अज् by choice: प्राजितुम्. */
    private const val KEPT = "2.4.56:na"

    private fun root(context: DerivationState) = context.rootForAdesha("01.0262")?.takeIf {
        sutra !in context.appliedSutras && "2.4.57" !in context.appliedSutras && KEPT !in it.establishedBySutras && context.ardhadhatukaVishaya() &&
            context.effectiveContext.requestedKrt.none { affix -> affix in setOf("घञ्", "अप्", "क्यप्", "घ") } }

    /** The affix begins with a वल् sound: थल्, व, म, the like endings of ātmanepada, तास्, स्य, सिच्, तृच् … */
    private fun valadi(context: DerivationState): Boolean {
        val rupa = context.effectiveContext.rupa
        if (context.effectiveContext.requestedSanadi.isNotEmpty()) return context.meansSan
        return when (rupa.lakara) {
            Lakara.LIT -> rupa.purusha == Purusha.MADHYAMA && rupa.vacana == Vacana.EKAVACANA ||
                rupa.purusha == Purusha.UTTAMA && rupa.vacana != Vacana.EKAVACANA
            null -> context.effectiveContext.requestedKrt.any { it in setOf("तृच्", "तुमुँन्", "तव्यत्") }
            else -> !context.effectiveContext.isAshirling
        }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceRootWith(requireNotNull(root(context)), "02.0043", sutra), "2.4.56 replaces अज् with वी.")

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        if (valadi(state)) listOf(apply(state), DerivationChange(root(state)!!.let { root -> state.copy(terms = state.terms.map { if (it.id == root.id) it.copy(establishedBySutras = it.establishedBySutras + KEPT) else it }) },
            "2.4.56 is optional before a valādi affix: अज् stays."))
        else listOf(apply(state))
}
