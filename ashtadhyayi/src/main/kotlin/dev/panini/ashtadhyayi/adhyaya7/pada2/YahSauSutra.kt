package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.Linga
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.110 replaces d with y in the feminine nominative singular. */
object YahSauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.110",
    text = "यः सौ",
    hindiExplanation = "स्त्रीलिङ्ग में सुँ परे होने पर इदम् के दकार को यकार आदेश होता है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720110,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val stem = idamBeforeSu(context) ?: return false
        return context.effectiveContext.rupa.linga == Linga.STRI &&
            stem.varnas.getOrNull(1) == Vyanjana.DA &&
            context.substitutions.any { it.targetId == stem.id && it.sutra == "7.2.108" }
    }
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(idamBeforeSu(context))
        return DerivationChange(context.replaceTermVarna(stem.id, 1, listOf(Vyanjana.YA), sutra)
            .copy(stage = DerivationStage.ANGAKARYA), "7.2.110 replaces the d occurrence with y before feminine su.")
    }
}
