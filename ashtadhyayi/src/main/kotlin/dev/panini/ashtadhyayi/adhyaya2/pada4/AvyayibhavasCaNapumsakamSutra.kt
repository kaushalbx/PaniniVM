package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 2.4.18 अव्ययीभावश्च — the compound is neuter. */
object AvyayibhavasCaNapumsakamSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.18",
    text = "अव्ययीभावश्च",
    hindiExplanation = "अव्ययीभाव समास नपुंसकलिङ्ग होता है।",
    type = SutraType.NITYA,
    chapter = 2,
    pada = 4,
    optional = false,
    kramaValue = 240018,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SAMJNA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.effectiveContext.samasaType == SamasaType.AVYAYIBHAVA &&
            context.terms.any { it.kind == TermKind.PRATIPADIKA && "2.4.18" !in it.establishedBySutras }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms.first { it.kind == TermKind.PRATIPADIKA }
        val state = context.replaceTerm(stem.id, stem.copy(establishedBySutras = stem.establishedBySutras + sutra))
            .copy(context = context.context.copy(rupa = context.context.rupa.copy(linga = Linga.NAPUMSAKA)))
        return DerivationChange(state, "2.4.18 establishes neuter gender for the avyayībhāva compound.")
    }
}
