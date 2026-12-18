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

/** 7.2.108 preserves final m against tyadādi atva (Kāśikā, SK 343). */
object IdamoMahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.108",
    text = "इदमो मः",
    hindiExplanation = "सुँ परे होने पर इदम् के अन्त्य मकार को मकार आदेश होता है; यह अत्व का अपवाद है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720108,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH,
    blocks = setOf("7.2.102"),
    dependencies = setOf("6.4.1"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val stem = idamBeforeSu(context) ?: return false
        return context.effectiveContext.rupa.linga != Linga.NAPUMSAKA &&
            stem.varnas.lastOrNull() == Vyanjana.MA &&
            context.substitutions.none { it.targetId == stem.id && it.sutra == sutra }
    }
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(idamBeforeSu(context))
        return DerivationChange(context.retainTermVarna(stem.id, stem.varnas.lastIndex,
            Vyanjana.MA, sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.2.108 explicitly retains final m in place of the otherwise applicable a substitution.")
    }
}
