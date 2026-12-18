package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.7 अतो हलादेर्लघोः: optionally, the light अ of a हल्-initial aṅga takes vṛddhi before इट्-सिच् in parasmaipada:
 * अपाठीत् / अपठीत्. 7.2.5 ह्म्यन्तक्षणश्वसजागृणिश्व्येदिताम् excludes roots ending in ह् म् य्, क्षण्, श्वस्, जागृ,
 * श्वि and the एदित् roots (अग्रहीत्, अस्यमीत्, अकखीत्). An अ lost by 6.4.48 still counts by 1.1.57
 * अचः परस्मिन् पूर्वविधौ, so the preceding अ is not upadhā there: अवधीत्.
 */
object AtoHaladerLaghohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.7",
    text = "अतो हलादेर्लघोः",
    hindiExplanation = "हलादि अङ्ग के लघु अकार को इडादि परस्मैपद सिच् परे विकल्प से वृद्धि होती है।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = true,
    kramaValue = 720007,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val noVrddhiFinals: Set<Varna> = setOf(Vyanjana.HA, Vyanjana.MA, Vyanjana.YA)

    private fun vowelIndex(context: DerivationState): Int? {
        val locus = sicLocus(context) ?: return null
        if (!locus.withIt || alreadyVrddhi(context, locus.dhatu)) return null
        if (context.substitutions.any { it.targetId == locus.dhatu.id && it.sutra == "6.4.48" } ||
            "6.4.48" in context.appliedSutras) return null
        val upadesha = rootUpadesha(locus.dhatu)
        if (upadesha.endsWith("ेँ") || upadesha in setOf("क्षणुँ", "श्वसँ", "जागृ", "टुओँश्वि")) return null // 7.2.5
        val v = locus.dhatu.varnas
        if (v.size < 3 || v.first() !is Vyanjana || v.last() !is Vyanjana || v.last() in noVrddhiFinals) return null
        // Light: the अ is followed by a single consonant, the aṅga's last sound.
        return (v.size - 2).takeIf { v[it] == Svara.A }
    }

    override fun matches(context: DerivationState) = vowelIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, requireNotNull(vowelIndex(context)), sutra,
            "7.2.7 optionally gives vṛddhi to the light अ of the हलादि aṅga before इट्-सिच्.")
    }
}
