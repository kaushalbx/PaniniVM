package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.75 परिस्कन्दः प्राच्यभरतेषु: among the eastern Bharatas (stated by the speaker) परिस्कन्द keeps its स्, so 8.3.74 gives no option there.
 */
internal object PariskandahPracyabharateshuSutra : ShatvaPratishedhaSutra("8.3.75", "परिस्कन्दः प्राच्यभरतेषु",
    "प्राच्य भरत देशों के प्रयोग में परिस्कन्द शब्द का सकार सकार ही रहता है।", 830075) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean =
        index == 0 && DerivationalEnvironment.PRACYA_BHARATA in state.context.environments &&
            state.upasargaVerb(term, setOf("स्कन्दिँर्"), setOf("परि"))
}
