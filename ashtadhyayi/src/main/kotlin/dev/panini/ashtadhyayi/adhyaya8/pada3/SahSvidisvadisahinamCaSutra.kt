package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.62 सः स्विदिस्वदिसहीनां च: with ṇic and सन्, the स् of स्विद्, स्वद् and सह् after the abhyāsa stays स्: सिस्वेदयिषति, सिसाहयिषति.
 */
internal object SahSvidisvadisahinamCaSutra : ShatvaPratishedhaSutra("8.3.62", "सः स्विदिस्वदिसहीनां च",
    "षकार वाला सन् परे रहते, णिजन्त स्विद्, स्वद् और सह् धातुओं के सकार को अभ्यास के बाद भी सकार ही रहता है, जैसे सिस्वेदयिषति, सिस्वादयिषति, सिसाहयिषति।", 830062) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean {
        if (index != 0 || term.kind != TermKind.DHATU || term.id == "abhyasa") return false
        if (state.previousTerm(term)?.id != "abhyasa") return false
        if (term.rootUpadesha() !in setOf("ञिष्विदाँ", "ष्वदँ", "षहँ")) return false
        val effective = state.allEffectiveTerms
        return effective.any { it.upadesha == "सन्" } && effective.any { it.upadesha == "णिच्" }
    }
}
