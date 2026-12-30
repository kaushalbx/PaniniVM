package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.70 आगस्त्यकौण्डिन्ययोरगस्तिकुण्डिनच्: the affix of आगस्त्य and कौण्डिन्य goes for many, and what is left becomes अगस्ति and कुण्डिन: अगस्तयः, कुण्डिनाः. */
object AgastyakaundinyayorSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.70", text = "आगस्त्यकौण्डिन्ययोरगस्तिकुण्डिनच्",
    hindiExplanation = "आगस्त्य और कौण्डिन्य के गोत्र-प्रत्यय का बहुत्व में लुक् तथा अगस्ति और कुण्डिनच् आदेश होते हैं।",
    type = SutraType.APAVADA, chapter = 2, pada = 4, optional = false, kramaValue = 240070,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("2.4.64", "4.1.114", "6.4.148", "7.2.117", "1.4.18"),
), DerivationSutra, StandingNishedha {
    private val substitutes = mapOf("अगस्त्य" to "अगस्ति", "कुण्डिनी" to "कुण्डिन")

    private fun found(state: DerivationState) = if (!state.isManyMen() || !state.isOneOf(setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA))) null
        else state.newTaddhita()?.takeIf { it.first.surface in substitutes }

    private fun keepsStem(state: DerivationState) = sutra in state.appliedSutras && state.context.rupa.vibhakti == null && state.terms.singleOrNull()?.kind == TermKind.PRATIPADIKA

    override fun matches(context: DerivationState) = found(context) != null || keepsStem(context)

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, affix) = found(context) ?: return DerivationChange(context, "2.4.70 leaves a stem.")
        val without = context.elideTaddhita(affix, sutra)
        return DerivationChange(without.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, substitutes.getValue(stem.surface).toVarnas(), emptyMap(), sutra),
            "2.4.70 elides ${affix.upadesha} and puts ${substitutes.getValue(stem.surface)}.")
    }
}
