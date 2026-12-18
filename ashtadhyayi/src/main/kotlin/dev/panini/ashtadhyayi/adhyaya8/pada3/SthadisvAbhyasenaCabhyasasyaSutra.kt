package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.ABHYASA_ORIGIN
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.64 स्थादिष्वभ्यासेन चाभ्यासस्य: for the roots of 8.3.65 from स्था on, the ष् after an इण्-final upasarga comes
 * even with the abhyāsa between, and the abhyāsa's own स् becomes ष् too. Kāśikā: अभितष्ठौ, परितष्ठौ; अभिषिषिक्षति,
 * परिषिषेच. Where the abhyāsa ends is known from the form's own derivation, never from its letters.
 */
object SthadisvAbhyasenaCabhyasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.64",
    text = "स्थादिष्वभ्यासेन चाभ्यासस्य",
    hindiExplanation = "स्था आदि धातुओं में अभ्यास बीच में होने पर भी उपसर्ग के बाद षत्व होता है, और अभ्यास के सकार को भी षकार होता है, जैसे अभितष्ठौ।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830064,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    /** The 8.3.65 roots from स्था on (स्था, सेध्, सिच्, सञ्ज्, स्वञ्ज्) and सद् of 8.3.66 (निषसाद, 8.3.118). */
    private val sthadi = setOf("ष्ठा", "षिधुँ", "षिधँ", "षिधूँ", "षिचँ", "षन्जँ", "ष्वन्जँ", "षदॢँ")

    private fun target(state: DerivationState): Pair<String, Int>? {
        for (index in 0 until state.terms.lastIndex) {
            val prefix = state.terms[index]
            val verb = state.terms[index + 1]
            if (state.samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA }) continue
            val last = prefix.varnas.lastOrNull() ?: continue
            if (!Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, last)) continue
            if (verb.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } !in sthadi) continue
            val origins = verb.completedPadaOrigins
            if (origins.size != verb.varnas.size) continue
            val abhyasa = origins.takeWhile { ABHYASA_ORIGIN in it }.size
            if (abhyasa == 0) continue
            // The root's स् after the abhyāsa, then the abhyāsa's own.
            if (verb.varnas.getOrNull(abhyasa) == Vyanjana.SA && !state.shatvaForbidden(verb, abhyasa)) return verb.id to abhyasa
            if (verb.varnas.first() == Vyanjana.SA && !state.shatvaForbidden(verb, 0)) return verb.id to 0
        }
        return null
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (id, at) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(id, at, listOf(Vyanjana.SSA), sutra),
            "8.3.64: ष् for the स् of a स्थादि root across its abhyāsa, and for the abhyāsa's own स्.")
    }
}
