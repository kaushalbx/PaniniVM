package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.114 प्रतिस्तब्धनिस्तब्धौ च: प्रतिस्तब्ध and निस्तब्ध keep their स्; 8.3.67 gives no ष् in them.
 */
internal object PratistabdhaNistabdhauCaSutra : ShatvaPratishedhaSutra("8.3.114", "प्रतिस्तब्धनिस्तब्धौ च",
    "प्रतिस्तब्ध और निस्तब्ध शब्दों में सकार को षकार नहीं होता।", 830114) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean =
        state.upasargaVerb(term, setOf("स्तन्भुँ"), setOf("प्रति", "नि")) && term.textFrom(index).startsWith("स्तब्ध")
}
