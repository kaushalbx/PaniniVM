package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.113 सेधतेर्गतौ: the स् of सिध् in the sense of going (षिधँ गत्याम्) never becomes ष्: विसेधति. The सेधति of 8.3.65 is षिधूँ.
 */
internal object SedhaterGatauSutra : ShatvaPratishedhaSutra("8.3.113", "सेधतेर्गतौ",
    "गति (जाने) के अर्थ वाले सिध् धातु (सेधति) के सकार को षकार नहीं होता, जैसे विसेधति।", 830113) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean =
        state.upasargaVerb(term, setOf("षिधँ", "षिधुँ")) &&
            term.sourceDhatuId?.let { DhatuPatha.find(it)?.artha }?.contains("गत्याम्") == true
}
