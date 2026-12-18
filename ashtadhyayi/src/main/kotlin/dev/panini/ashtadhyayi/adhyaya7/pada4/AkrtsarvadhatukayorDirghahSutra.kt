package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.4.25 अकृत्सार्वधातुकयोर्दीर्घः: a final इ or उ is lengthened before it: चीयात्, जीयात्, स्तूयात्. */
object AkrtsarvadhatukayorDirghahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.25",
    text = "अकृत्सार्वधातुकयोर्दीर्घः",
    hindiExplanation = "कृत् और सार्वधातुक से भिन्न यकारादि कित्-ङित् प्रत्यय परे अजन्त अङ्ग को दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740025,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val long: Map<Varna, Varna> = mapOf(Svara.I to Svara.II, Svara.U to Svara.UU)
    // The रि of 7.4.28 (रिङ्, not 7.4.27 रीङ्) stays short: क्रियात्.
    private fun root(context: DerivationState) = rootBeforeKitYasut(context)?.takeIf {
        it.varnas.lastOrNull() in long && RingShayaglingkshuSutra.sutra !in context.appliedSutras
    }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(long.getValue(root.varnas.last())), sutra),
            "7.4.25 lengthens the final vowel of the aṅga before the kit liṅ.")
    }
}
