package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.94: स्थूलोतुः or स्थूलौतुः, बिम्बोष्ठी or बिम्बौष्ठी; only in a compound. */
object OtvoshthayohSamaseVartika : EkadeshaVartika(
    "otvoshthayoh-samase", "6.1.94", "ओत्वोष्ठयोः समासे वा पररूपं वक्तव्यम्",
    "समास में ओतु और ओष्ठ परे विकल्प से पररूप होता है।", Result.PARARUPA, vibhasha = true,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        state.inCompound() && right.beginsWith("ओतु", "ओतव्", "ओष्ठ्")
}
