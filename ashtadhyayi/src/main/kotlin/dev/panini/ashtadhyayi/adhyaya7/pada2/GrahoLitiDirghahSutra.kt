package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.37: the इट् of ग्रह् is long except in लिट्: गृहीत्वा, ग्रहीतुम्. */
object GrahoLitiDirghahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.37", text = "ग्रहोऽलिटि दीर्घः",
    hindiExplanation = "ग्रह् धातु से उत्तर इट् को दीर्घ होता है, लिट् को छोड़कर।",
    type = SutraType.NITYA, chapter = 7, pada = 2, optional = false, kramaValue = 720037,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.IT_PROCESSING,
), DerivationSutra {
    private val grah = setOf(
        listOf(Vyanjana.GA, Vyanjana.RA, Svara.A, Vyanjana.HA),
        listOf(Vyanjana.GA, Svara.R, Vyanjana.HA),
        listOf(Vyanjana.GA, Svara.R, Svara.A, Vyanjana.HA),
    )

    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara == Lakara.LIT) return false
        // 6.4.62: the इट् of the चिण्वद्भाव is not lengthened (ग्राहिष्यते).
        if (context.allEffectiveTerms.any { dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.CINVAT in it.establishedBySutras }) return false
        if (dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.awaits(context)) return false
        val index = context.terms.indexOfFirst { it.id == "it-agama" }
        val root = context.terms.getOrNull(index - 1) ?: return false
        return root.kind == TermKind.DHATU && root.varnas in grah && root.sourceDhatuId.let { it == null || it == "09.0071" } && context.terms[index].varnas == listOf(Svara.I)
    }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.replaceTermVarna("it-agama", 0, listOf(Svara.II), sutra),
        "7.2.37 lengthens the इट् of ग्रह्.",
    )
}
