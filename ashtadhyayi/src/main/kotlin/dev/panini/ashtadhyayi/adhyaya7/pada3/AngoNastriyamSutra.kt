package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.Linga
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.120: āṅo nā'strīyām.
 * The instrumental singular affix 'ṭā' (referred to as 'āṅ') is replaced by 'nā'
 * after a 'ghi' stem that is not feminine.
 */
object AngoNastriyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.120",
    text = "आङ्ो नाऽस्त्रियाम्",
    hindiExplanation = "स्त्रीलिङ्ग से भिन्न घि संज्ञक अङ्ग के बाद टा (आङ्) को ना आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730120,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    dependencies = setOf("6.4.1", "1.4.7")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // 1. Stem must be 'ghi'
        val isGhi = context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.GHI }
        if (!isGhi) return false

        // 2. Stem must not be feminine (a-strīyām)
        val isFeminine = context.effectiveContext.rupa.linga == Linga.STRI
        if (isFeminine) return false

        // 7.1.75 takes अस्थि, दधि, सक्थि and अक्षि: दध्ना.
        if ("7.1.75" in context.appliedSutras || dev.panini.ashtadhyayi.adhyaya7.pada1.AsthidadhisakthyaksnamAnangUdattahSutra.named(context) != null) return false

        // क्रोष्टु may first become क्रोष्टृ (7.1.97), which waits for the ट् to go: क्रोष्ट्रा.
        if (stem.upadesha == "क्रोष्टु" && affix.varnas != listOf(dev.panini.shiksha.Svara.AA)) return false

        // 3. Affix must be ṭā
        return affix.upadesha == "टा"
    }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        val newAffixSurface = "ना"

        return DerivationChange(
            state = context.replaceWholeAffix(affix.id, newAffixSurface, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume, upadesha = "ना")
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.120: Replaced 'ṭā' affix with 'nā' after non-feminine ghi stem."
        )
    }
}
