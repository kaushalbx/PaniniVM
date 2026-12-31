package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 6.1.101: होतॢकार beside होतॄकार. */
object LtiLVaVacanamVartika : EkadeshaVartika(
    "lti-l-va", "6.1.101", "ऌति ऌ वा वचनम्",
    "ऋ से परे ऌ हो तो विकल्प से ह्रस्व ऌ एकादेश होता है।", Result.PARARUPA, vibhasha = true,
) {
    /** The long vowel of the sūtra is what is said where no choice is stated. */
    override val appliesByDefault = false

    override fun meets(left: Varna?, right: Varna?) = left in setOf(Svara.R, Svara.RR) && right == Svara.L

    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) = true
}
