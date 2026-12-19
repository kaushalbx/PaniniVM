package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.55 अनुपसर्गात्फुल्लक्षीबकृशोल्लाघाः: with no upasarga, the niṣṭhā forms फुल्ल (ञिफला: उ for अ, ल for त), क्षीब
 * and कृश (the त dropped), and उल्लाघ (उत् + लाघृ, the त dropped) are read as they stand, with no इट्. The Kāśikā
 * says the उ and the lack of इट् in फुल्ल come from other rules; this engine lacks those, so the sūtra does them here.
 * With another upasarga the regular forms stand: प्रक्षीबित, प्रकृशित, प्रोल्लाघित.
 */
object AnupasargatPhullaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.55",
    text = "अनुपसर्गात्फुल्लक्षीबकृशोल्लाघाः",
    hindiExplanation = "उपसर्ग के बिना फुल्ल, क्षीब और कृश, और उत् के साथ उल्लाघ — ये निष्ठा-रूप ऐसे ही सिद्ध होते हैं।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820055,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private class Site(val root: DerivationTerm, val it: DerivationTerm?, val affix: DerivationTerm, val id: String)

    private fun site(state: DerivationState): Site? {
        if (sutra in state.appliedSutras) return null
        val index = state.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = state.terms.getOrNull(index) ?: return null
        val rest = state.terms.drop(index + 1).filter { it.varnas.isNotEmpty() }
        val it = rest.firstOrNull()?.takeIf { it.upadesha == "इट्" }
        val affix = (if (it != null) rest.getOrNull(1) else rest.firstOrNull()) ?: return null
        if (!affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) || affix.varnas.first() != Vyanjana.TA) return null
        val id = root.sourceDhatuId ?: return null
        val upasarga = state.nisthaUpasarga()?.upadesha
        val fits = when (id) {
            // Vārttika उत्फुल्लसंफुल्लयोः: फुल्ल after उत् and सम् too.
            "01.0594" -> upasarga == null || upasarga in setOf("उद्", "उत्", "सम्")
            "01.0442", "04.0140" -> upasarga == null
            "01.0119" -> upasarga == "उद्" || upasarga == "उत्"
            else -> false
        }
        return if (fits) Site(root, it, affix, id) else null
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        var state = context
        site.it?.let { state = state.deleteTermVarnas(it.id, 0, it.varnas.size, sutra) }
        state = if (site.id == "01.0594") {
            val a = site.root.varnas.indexOf(Svara.A)
            state.replaceTermVarna(site.root.id, a, listOf(Svara.U), sutra)
                .replaceTermVarna(site.affix.id, 0, listOf(Vyanjana.LA), sutra)
        } else state.deleteTermVarnas(site.affix.id, 0, 1, sutra)
        return DerivationChange(state, "8.2.55 gives the niṣṭhā form as the sūtra reads it, with no इट्.")
    }
}
