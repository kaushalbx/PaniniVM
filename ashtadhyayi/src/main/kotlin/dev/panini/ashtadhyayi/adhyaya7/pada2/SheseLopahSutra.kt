package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.SupAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.personalPronounIdentity
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** Siddhāntakaumudī's ṭi-lopa interpretation; ā/y domains and duals are excluded. */
object SheseLopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.90",
    text = "शेषे लोपः",
    hindiExplanation = "आत्व-यत्व से भिन्न शेष विभक्तियों में युष्मदस्मदोः टि का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720090,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        val stem = context.terms.getOrNull(context.terms.lastIndex - 1) ?: return false
        val source = context.terms.last().sourceSupAffix ?: return false
        return stem.kind == TermKind.PRATIPADIKA && stem.personalPronounIdentity() != null &&
            stem.varnas.lastOrNull() == Vyanjana.DA && stem.varnas.any { it is Svara } &&
            // The fifth and sixth cases and the plural of the fourth first take their own endings (7.1.27, 7.1.30–7.1.33).
            (source.vibhakti == Vibhakti.PRATHAMA || source == SupAffix.NGE || context.terms.last().establishedBySutras.any { it in pronounSupSubstitutes }) &&
            stem.pendingBaseComposition == null && source.vacana != Vacana.DVIVACANA && source.vibhakti in
            setOf(Vibhakti.PRATHAMA, Vibhakti.CHATURTHI, Vibhakti.PANCHAMI, Vibhakti.SASTHI)
    }
    override fun apply(context: DerivationState): DerivationChange {
        require(matches(context))
        val stem = context.terms[context.terms.lastIndex - 1]
        val start = stem.varnas.indexOfLast { it is Svara }
        return DerivationChange(context.deleteTermVarnas(stem.id, start, stem.varnas.size - start, sutra)
            .copy(stage = DerivationStage.ANGAKARYA), "7.2.90 deletes the remaining ṭi portion in the specified residual cases.")
    }
}
