package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.111: gher ṅiti.
 * A 'ghi' designated stem gets guṇa substitution when followed by a ṅit affix.
 */
object GherNitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.111",
    text = "घेर्ङिति",
    hindiExplanation = "ङित् प्रत्यय परे होने पर घि संज्ञक अङ्ग के अन्त्य को गुण होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730111,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    nimittaScope = NimittaScope.EXTERNAL,
    dependencies = setOf("6.4.1", "1.4.7")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // In the neuter the नुम् of 7.1.73 comes before this guṇa (vārttika): वारिणे, मधुनः.
        // A neuter stem declined as the masculine by 7.1.74 is not held back: शुचये.
        if (context.effectiveContext.rupa.linga == dev.panini.core.Linga.NAPUMSAKA && context.terms.none { dev.panini.ashtadhyayi.adhyaya7.pada1.TrtiyadishuBhashitapumskamSutra.masculine(it) }) return false
        // A sup licensed for luk cannot trigger external aṅga guṇa before
        // the later deletion phase (1.1.63 न लुमताङ्गस्य).
        if (dev.panini.ashtadhyayi.adhyaya2.pada4.AvyayadApsupahSutra.matches(context)) return false
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false
        // सुपि (7.3.102) continues: the ञ्यङ् of आवन्त्य is no case ending.
        if (context.terms.last().id == "taddhita") return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // 1. Stem must be 'ghi'
        val isGhi = context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.GHI }
        if (!isGhi) return false

        if (stem.varnas.lastOrNull() !in setOf(Svara.I, Svara.U)) return false

        // 2. Affix must be 'ṅit' (marked with ṅ)
        // 1.1.56: Check effective markers
        val isNgit = affix.hasEffectiveMarker(ItMarker.NGIT)

        return isNgit
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val source = stem.varnas.last() as Svara
        val replacement = requireNotNull(Varnamala.getGuna(source))

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, replacement, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.111: Applied guna (${replacement.toDevanagari()}) to 'ghi' stem before ṅit affix."
        )
    }
}
