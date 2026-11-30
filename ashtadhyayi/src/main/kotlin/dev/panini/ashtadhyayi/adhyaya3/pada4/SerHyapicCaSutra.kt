package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.Lakara
import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 3.4.87: ser hyapic ca. */
object SerHyapicCaSutra : Sutra<DerivationState, DerivationChange>(
    "3.4.87", "सेर्ह्यपिच्च", "लोट् में सिप् के स्थान पर हि आदेश होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 4, optional = false, kramaValue = 340087,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val affix = context.terms.lastOrNull() ?: return false
        return context.effectiveContext.rupa.lakara == Lakara.LOT && affix.upadesha == "सिप्" &&
            "3.4.87" !in context.appliedSutras &&
            ((context.stage == DerivationStage.PADA_FORMED && affix.surface.isNotEmpty()) ||
                (context.stage == DerivationStage.IT_PROCESSED && affix.surface.isEmpty()))
    }
    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        // हि for every root: 6.4.101 makes it धि after हु or a झल्-final aṅga, and 6.4.105/6.4.106 elide it after
        // an अ-final aṅga or an असंयोगपूर्व उ-final affix. No gaṇa decides the substitute.
        val replacement = "हि"
        val replaced = context.replaceWholeAffix(
            affix.id, replacement, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume,
        )
        val substitute = replaced.terms.first { it.id == affix.id }
        val sthani = substitute.sthaniProps
        val explicitlyApit = substitute.copy(
            itMarkers = substitute.itMarkers - ItMarker.P,
            sthaniProps = sthani?.copy(itMarkers = sthani.itMarkers - ItMarker.P),
        )
        return DerivationChange(
            replaced.replaceTerm(affix.id, explicitlyApit).copy(stage = DerivationStage.PADA_FORMED),
            "3.4.87 replaces सिप् with हि and establishes the substitute as apit.",
        )
    }
}
