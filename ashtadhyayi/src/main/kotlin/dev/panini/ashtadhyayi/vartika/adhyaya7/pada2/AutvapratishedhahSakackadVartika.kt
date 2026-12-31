package dev.panini.ashtadhyayi.vartika.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.2.107: असुकः beside असकौ: where अदस् with अकच् goes without औ, the अ after स् is उ. */
object AutvapratishedhahSakackadVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.2.107:sakackad", text = "औत्वप्रतिषेधः साकच्काद् वा वक्तव्यः सादुत्वं च",
    hindiExplanation = "अकच्-सहित अदस् से औ विकल्प से नहीं होता, तब सकार के बाद उ होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 2, kramaValue = 720107, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val source = SutraSource.Vartika("7.2.107", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.2.107.htm")

    private fun place(state: DerivationState): Pair<DerivationTerm, Int>? {
        val (stem, affix) = state.terms.takeLast(2).takeIf { it.size == 2 } ?: return null
        val at = stem.varnas.indexOf(Vyanjana.SA) + 1
        return (stem to at).takeIf { stem.upadesha == "अदकस्" && affix.sourceSupAffix == SupAffix.SU && state.substitutions.any { it.targetId == stem.id && it.sutra == "7.2.102" } &&
            at > 0 && stem.varnas.getOrNull(at) == Svara.A }
    }

    override fun matches(context: DerivationState) = place(context) != null

    override fun apply(context: DerivationState) = requireNotNull(place(context)).let { (stem, at) ->
        DerivationChange(context.replaceTermVarna(stem.id, at, listOf(Svara.U), sutra).copy(stage = DerivationStage.ANGAKARYA), "$text: उ after स् in ${stem.surface}.") }
}
