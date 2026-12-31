package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.20: पाकिम, त्यागिम, सेकिम, कुट्टिम. */
object BhavapratyayantadImapVartika : TaddhitaAffixSutra(
    "vartika:4.4.20:bhavapratyayantad-imap", "भावप्रत्ययान्तादिमब् वक्तव्यः",
    "भाव प्रत्यय अन्त वाले शब्द से उससे निर्वृत्त अर्थ में इमप् होता है।",
    setOf(DerivationalMeaning.NIRVRTTA), listOf("इमप्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पाक", "त्याग", "सेक", "कुट्ट")
}
