package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.*
import dev.panini.pratyahara.ItMarker
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.*
import dev.panini.sutra.*

private val MAY = Pratyahara(Vyanjana.MA, ItMarker.Y)

/**
 * 8.3.33 मय उञो वो वा: the nipāta उ (उञ्) after a मय् (a stop other than ञ्) and before a vowel optionally becomes
 * व्. Kāśikā: शमु अस्तु / शम्वस्तु, किमु उक्तम् / किम्वुक्तम्. The उ, a one-vowel nipāta, is pragṛhya (1.1.14), so
 * without this sūtra it stays apart. Being in the tripādī, the व् is not seen by 8.3.23 (शम्वस्तु, not *शंवस्तु).
 */
object MayaUnoVoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.33", text = "मय उञो वो वा",
    hindiExplanation = "मय् से परे उञ् को अच् परे होने पर विकल्प से वकार आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 3, optional = true, kramaValue = 830033,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? {
        val engine = Ashtadhyayi.pratyaharaEngine
        return (1 until state.terms.lastIndex).firstNotNullOfOrNull { index ->
            val u = state.terms[index]
            val before = state.terms[index - 1].varnas.lastOrNull()
            val after = state.terms[index + 1].varnas.firstOrNull()
            u.takeIf {
                u.varnas == listOf(Svara.U) &&
                    state.samjnas.any { it.targetId == u.id && it.samjna == Samjna.NIPATA } &&
                    before != null && engine.contains(MAY, before) &&
                    after != null && engine.contains(Pratyahara.AC, after)
            }
        }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val u = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(u.id, 0, listOf(Vyanjana.VA), sutra),
            "8.3.33 optionally substitutes व् for the nipāta उ after a मय् before a vowel.")
    }
}
