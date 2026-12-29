package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.119: acca gheḥ.
 * Before the locative singular affix 'ṅi', 'au' is substituted for 'ṅi',
 * and 'a' is substituted for the final 'i/u' of a 'ghi' stem.
 */
object AccaGhehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.119",
    text = "अच्च घेः",
    hindiExplanation = "ङि परे होने पर घि संज्ञक अङ्ग के अन्त्य को अकार होता है और ङि के स्थान पर औ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730119,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    dependencies = setOf("6.4.1", "1.4.7")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (dev.panini.ashtadhyayi.adhyaya2.pada4.AvyayadApsupahSutra.matches(context)) return false
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // क्रोष्टु may first be like a stem in तृच् (7.1.97), which waits for the markers of ङि to go: क्रोष्टरि, क्रोष्टौ.
        if (stem.upadesha == "क्रोष्टु" && affix.itDesignations.isNotEmpty() || stem.upadesha == "क्रोष्टु" && affix.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.NGA) return false

        val isGhi = context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.GHI }
        if (!isGhi) return false
        if (context.effectiveContext.rupa.linga == dev.panini.core.Linga.NAPUMSAKA) return false // नुम् (7.1.73) comes first: वारिणि

        // This operation consumes the current ṅi; retained sthānin identity must not reapply it.
        return affix.upadesha == SupAffix.NGI.upadesha
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        val newAffixVarnas = listOf(Svara.AU)

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.A), sutra)
                .replaceWholeAffix(affix.id, newAffixVarnas, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume, upadesha = "औ")
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.119: Substituted 'a' for ghi-stem vowel and 'au' for 'ṅi'."
        )
    }
}
