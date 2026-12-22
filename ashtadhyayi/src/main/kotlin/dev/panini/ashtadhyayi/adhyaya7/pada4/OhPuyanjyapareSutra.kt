package dev.panini.ashtadhyayi.adhyaya7.pada4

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

/**
 * 7.4.80 ओः पुयण्ज्यपरे: before सन्, an abhyāsa ending in उ takes इ when the root's next sound is a labial (पु), a
 * यण् or ज् followed by अ: पिपविषते (पू), यियविषति (यु), जिजविषति (जु), बिभावयिषति. Otherwise बुभूषति. These forms
 * need 1.1.59 द्विर्वचनेऽचि (the abhyāsa copied from the root before guṇa) and 7.2.74, which are not yet modelled.
 */
object OhPuyanjyapareSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.80",
    text = "ओः पुयण्ज्यपरे",
    hindiExplanation = "सन् परे रहते, उवर्णान्त अभ्यास के बाद पवर्ग, यण् या ज् हो और उसके बाद अ हो, तो अभ्यास के उ को इ होता है, जैसे पिपविषते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740080,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val puYanJ = setOf(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA,
        Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA, Vyanjana.JA)

    private fun site(context: DerivationState) = context.terms.firstOrNull { it.id == "abhyasa" }?.takeIf { abhyasa ->
        val index = context.terms.indexOf(abhyasa)
        val next = context.terms.drop(index + 1).flatMap { it.varnas }
        sutra !in context.appliedSutras && context.allEffectiveTerms.any { it.upadesha == "सन्" } &&
            abhyasa.varnas.size == 2 && abhyasa.varnas[1] == Svara.U &&
            next.getOrNull(0) in puYanJ && next.getOrNull(1) in setOf(Svara.A, Svara.AA) // अवर्णपरे: पिपविषते, यियावयिषति
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(abhyasa.id, 1, listOf(Svara.I), sutra), "7.4.80: the abhyāsa's उ becomes इ.")
    }
}
