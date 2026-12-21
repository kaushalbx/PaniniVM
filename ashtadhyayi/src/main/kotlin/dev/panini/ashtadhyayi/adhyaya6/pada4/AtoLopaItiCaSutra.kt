package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.64 आतो लोप इटि च: an aṅga ending in आ loses it before a vowel-initial kit or ṅit ārdhadhātuka affix
 * (अचि क्ङिति from 6.4.63) and before इट्: ददतुः, ददुः, ददिव, ददिथ (लिट् is ārdhadhātuka by 3.4.115, its apit
 * endings kit by 1.2.5).
 */
object AtoLopaItiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.64", text = "आतो लोप इटि च",
    hindiExplanation = "आकारान्त अङ्ग के आ का लोप अजादि कित्-ङित् आर्धधातुक तथा इट् परे होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640064,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA, dependencies = setOf("6.4.1"),
), DerivationSutra {
    private fun stem(context: DerivationState) = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        .takeIf { it >= 0 && context.terms[it].varnas.lastOrNull() == Svara.AA }

    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        // The vārttika on 6.4.114 has settled the आ of दरिद्रा, though this rule does not see that work.
        if ("6.4.114-v1" in context.appliedSutras) return false
        // 1.1.59 द्विर्वचनेऽचि: before चङ् the root is doubled with its आ still there: अदधत्.
        if (context.terms.any { it.upadesha == "चङ्" } && context.terms.none { it.id == "abhyasa" }) return false
        val index = stem(context) ?: return false
        val next = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return false
        if (next.kind == TermKind.AGAMA && next.upadesha == "इट्") return true
        if (next.kind != TermKind.PRATYAYA || next.varnas.first() !is Svara) return false
        val ardhadhatuka = context.samjnas.any { it.targetId == next.id && it.samjna == Samjna.ARDHADHATUKA }
        // 1.2.5 records its kit atideśa on the ending.
        return ardhadhatuka && (next.hasEffectiveMarker(ItMarker.KIT) || next.hasEffectiveMarker(ItMarker.NGIT) || "1.2.5" in next.establishedBySutras)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[requireNotNull(stem(context))]
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, emptyList(), sutra),
            "6.4.64 deletes the final आ of ${stem.surface} before a vowel-initial kit/ṅit ārdhadhātuka affix or इट्.")
    }
}
