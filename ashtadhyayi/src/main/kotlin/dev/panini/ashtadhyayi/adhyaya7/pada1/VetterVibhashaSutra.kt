package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.7 वेत्तेर्विभाषा: संविदते, संविद्रते; संविदताम्, संविद्रताम्; समविदत, समविद्रत. */
object VetterVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.7", text = "वेत्तेर्विभाषा",
    hindiExplanation = "विद् (अदादि) से पर झ के अत् को विकल्प से रुट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710007,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false

    /** The अत् that stands for झ by 7.1.5. */
    internal fun at(context: DerivationState, root: String) = context.terms.last().takeIf { "7.1.5" in context.appliedSutras && it.upadesha == "झ" && it.varnas.take(2) == listOf(Svara.A, Vyanjana.TA) &&
        context.verbalRoot()?.sourceDhatuId == root && context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && at(context, "02.0059") != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, 0, listOf(Vyanjana.RA, Svara.A), sutra), "7.1.7 adds रुट् to the अत् that stands for झ.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.7 declined.", applied = false))
}
