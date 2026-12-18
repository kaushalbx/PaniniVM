package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.82 अग्नेः स्तुत्स्तोमसोमाः: in a compound the स् of स्तुत्, स्तोम and सोम after अग्नि becomes ष्: अग्निष्टुत्, अग्निष्टोमः, अग्नीषोमौ (with ई by 6.3.27).
 */
internal object AgnehStutstomasomahSutra : ShatvaSutra("8.3.82", "अग्नेः स्तुत्स्तोमसोमाः",
    "समास में अग्नि के बाद स्तुत्, स्तोम और सोम के सकार को षकार होता है, जैसे अग्निष्टुत्, अग्निष्टोमः, अग्नीषोमौ।", 830082) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("अग्नि", "अग्नी"), startsWithAny("स्तुत", "स्तोम", "सोम"), compound = true, upasarga = false)
}
