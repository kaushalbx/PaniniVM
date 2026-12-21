package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.Lakara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 3.4.80: थासस्से. */
object ThasasseSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.80",
    text = "थासस्से",
    hindiExplanation = "टित् लकार में आत्मनेपद के थास् प्रत्यय के स्थान पर से होता है।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 4,
    optional = false,
    kramaValue = 340080,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // The इट् of 7.2.77 and 7.2.78 is in front of an ending that already has its form: ईडिषे, ईडिध्वे.
        if ("7.2.77" in context.appliedSutras || "7.2.78" in context.appliedSutras) return false
        val ending = context.terms.last()
        return context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LET, Lakara.LIT, Lakara.LOT, Lakara.LRT, Lakara.LUT) &&
            context.appliedSutras.none { it == "3.4.96" || it == "7.3.95" } &&
            "3.4.91" !in context.appliedSutras &&
            ending.matchesUpadesha("थास्") &&
            ending.varnas != listOf(Vyanjana.SA, Svara.E)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        return DerivationChange(
            context.replaceWholeAffix(ending.id, listOf(Vyanjana.SA, Svara.E), sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume),
            "3.4.80 replaces the Ātmanepada थास् ending with से.",
        )
    }
}
