package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDirgha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.16: अज्झनगमां सनि — a final vowel of an aṅga is lengthened before सन्. */
object AjjhanagamamSaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.16",
    text = "अज्झनगमां सनि",
    hindiExplanation = "सन् परे अजन्त अङ्ग के अन्त्य स्वर का दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640016,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val lengthenable = setOf(Svara.I, Svara.U, Svara.R)

    override fun matches(context: DerivationState): Boolean {
        if (context.terms.none { it.kind == TermKind.PRATYAYA && it.matchesAffix(SanadiAffix.SAN) }) return false
        // झलि (from 6.4.15): only a jhal-initial सन् lengthens; one with इट् does not (पिपविषते, सिस्मयिषते).
        if (context.allEffectiveTerms.any { it.upadesha == "इट्" } || context.droppedTerms.any { it.upadesha == "इट्" }) return false
        // The aṅga, not the subsequently designated abhyāsa, receives this operation.
        // Requiring the reduplication to exist also preserves the grammatical order 6.1.9 → 6.4.16.
        val anga = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        // A root in ऋ takes its इर् or उर् (7.1.100, 7.1.102) first and is doubled with that vowel: बुभूर्षति, सुस्वूर्षति.
        // So does उङ्, whose second syllable is the स of सन् itself: ऊषिषते.
        if (context.terms.none { it.id == "abhyasa" } && anga.varnas != listOf<Varna>(Svara.U) && (anga.varnas.lastOrNull() != Svara.R || anga.varnas.count { it is Svara } != 1)) return false
        return index(context, anga) != null
    }

    /** The final vowel, or the अ of हन् and of the गम् that stands for इङ् (Kāśikā: गमेरिङादेशस्य): जिघांसति, अधिजिगांसते. */
    private fun index(context: DerivationState, anga: dev.panini.derivation.DerivationTerm): Int? {
        val hanGam = anga.upadesha == "हनँ" || "2.4.48" in context.appliedSutras
        return if (hanGam) anga.varnas.lastIndexOf(Svara.A).takeIf { it >= 0 } else anga.varnas.lastIndex.takeIf { it >= 0 && anga.varnas[it] in lengthenable }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val anga = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val index = requireNotNull(index(context, anga))
        val replacement = (anga.varnas[index] as Svara).toDirgha()
        return DerivationChange(
            state = context.replaceTermVarna(anga.id, index, listOf(replacement), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "6.4.16 lengthens the vowel of ${anga.surface} before सन्.",
        )
    }
}
