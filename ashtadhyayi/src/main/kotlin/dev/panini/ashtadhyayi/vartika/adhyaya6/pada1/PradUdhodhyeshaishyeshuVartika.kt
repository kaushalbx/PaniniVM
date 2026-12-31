package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.core.KrtAffix
import dev.panini.derivation.*

/** Vārttika on 6.1.89: प्रौढः, प्रौढिः, प्रैषः, प्रैष्यः. */
object PradUdhodhyeshaishyeshuVartika : EkadeshaVartika(
    "prad-udhodhyeshaishyeshu", "6.1.89", "प्रादूढोढ्येषैष्येषु वृद्धिर्वक्तव्या",
    "प्र के बाद ऊढ, ऊढि, एष, एष्य आएँ तो वृद्धि होती है।", Result.VRDDHI,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        left.isWord("प्र") && if (right.kind == TermKind.DHATU) beforeItsKrt(right, state) else
            right.beginsWith("ऊढ्") && !right.beginsWith("ऊढव") || right.isWord("एष") || right.beginsWith("एषः", "एषम्", "एष्यः", "एष्यम्")

    /** While the word is still being made: इष् before घञ् and ण्यत्. एषिष्यति, a verb, is not meant, nor ऊढवत्, another word. */
    private fun beforeItsKrt(root: DerivationTerm, state: DerivationState) =
        root.isWord("एष्") && state.followingAffix(root)?.affix?.matchesAnyAffix(KrtAffix.GHAN, KrtAffix.NYAT) == true
}
