package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.118 सदिष्वञ्जोः परस्य लिटि: in लिट् the स् after the abhyāsa of सद् and स्वञ्ज् does not become ष्; the abhyāsa itself does (8.3.64): निषसाद, अभिषस्वजे. A later स् would be the सन् of a desiderative, which is not लिट्.
 */
internal object SadishvanjohParasyaLitiSutra : ShatvaPratishedhaSutra("8.3.118", "सदिष्वञ्जोः परस्य लिटि",
    "लिट् में सद् और स्वञ्ज् धातुओं के अभ्यास के बाद वाले सकार को षकार नहीं होता, अभ्यास के सकार को होता है, जैसे निषसाद, अभिषस्वजे।", 830118) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean {
        if (!state.upasargaVerb(term, setOf("षदॢँ", "ष्वन्जँ"))) return false
        val abhyasa = term.abhyasaLength()
        if (abhyasa == 0 || index != abhyasa) return false
        return term.varnas.drop(abhyasa + 1).none { it == Vyanjana.SA || it == Vyanjana.SSA }
    }
}
