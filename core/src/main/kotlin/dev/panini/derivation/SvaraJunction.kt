package dev.panini.derivation

enum class SvaraJunctionKind { YAN, EKADESHA }

/**
 * A place where two vowels with accents met. For [SvaraJunctionKind.YAN] the left vowel became a semivowel and
 * [vowelIndex] is the vowel after it; for [SvaraJunctionKind.EKADESHA] it is the single vowel that replaced both.
 */
data class SvaraJunction(
    val kind: SvaraJunctionKind,
    val left: AccentType,
    val right: AccentType,
    val vowelIndex: Int,
    /** The right vowel began a word (पदादि), as 8.2.6 needs. */
    val padadi: Boolean,
    /** 6.1.174: a vowel-initial case ending that is not सर्वनामस्थान follows, and a consonant stands before the यण्. */
    val ajadiVibhakti: Boolean = false,
)

/** Gives the vowel at [vowelIndex] this accent in place of the one it had. */
fun DerivationState.reassignSvara(vowelIndex: Int, accent: AccentType, sutra: String): DerivationState =
    copy(svaraAssignments = svaraAssignments.filter { it.vowelIndex != vowelIndex } +
        SvaraAssignment(vowelIndex, accent, SvaraAssignmentSource.Sutra(sutra)))
