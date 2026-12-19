package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.9: मादुपधायाश्च मतोर्वोऽयवादिभ्यः.
 * मतुप् becomes वत् after a stem that ends in म् or अ/आ, or has one of them as its penultimate sound, unless the
 * stem is one of यवादि.
 */
object MatorVahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.9",
    text = "मादुपधायाश्च मतोर्वोऽयवादिभ्यः",
    hindiExplanation = "मकारान्त, अकारान्त तथा म-कार उपधा वाले अङ्ग से परे मतुप् के मकार को वकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820009,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val stem = context.matupSite()?.stem ?: return false
        if (stem.isYavadi("8.2.9")) return false
        val ma = setOf(Svara.A, Svara.AA, Vyanjana.MA)
        return stem.varnas.lastOrNull() in ma || stem.varnas.getOrNull(stem.varnas.size - 2) in ma
    }


    override fun apply(context: DerivationState): DerivationChange {
        val matupTerm = context.terms.first { it.upadesha == "मतुँप्" }
        return DerivationChange(
            state = context.replaceWholeAffix(
                id = matupTerm.id,
                surface = "वत्",
                sutra = sutra,
                policy = WholeAffixDesignationPolicy.PreserveAndRemap(emptyList()),
            ).copy(
                stage = maxOf(context.stage, DerivationStage.ANGAKARYA)
            ),
            explanation = "8.2.9 changes मतुप् (मत् → वत्) after a/m-ending stem."
        )
    }
}
