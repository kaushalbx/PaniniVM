package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.116 स्तम्भुसिवुसहां चङि: with चङ् the upasarga gives no ष् to the स् of स्तम्भ्, सिव्, सह्: अभ्यतस्तम्भत्, पर्यसीषिवत्, पर्यसीषहत्. The caṅ form is the अट् with an abhyāsa after it.
 */
internal object StambhuSivuSahamCangiSutra : ShatvaPratishedhaSutra("8.3.116", "स्तम्भुसिवुसहां चङि",
    "चङ् परे रहते स्तम्भ्, सिव् और सह् धातुओं के सकार को उपसर्ग के कारण षकार नहीं होता, जैसे अभ्यतस्तम्भत्, पर्यसीषिवत्, पर्यसीषहत्।", 830116) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean {
        if (!state.upasargaVerb(term, setOf("स्तन्भुँ", "षिवुँ", "षहँ")) || term.varnas.firstOrNull() != Svara.A) return false
        val abhyasa = term.completedPadaOrigins.size == term.varnas.size &&
            term.completedPadaOrigins.any { dev.panini.derivation.ABHYASA_ORIGIN in it }
        return abhyasa || term.beginsWith("असीष") || term.beginsWith("अतस्त")
    }
}
