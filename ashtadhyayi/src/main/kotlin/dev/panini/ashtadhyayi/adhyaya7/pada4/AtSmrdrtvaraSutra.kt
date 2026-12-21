package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.95 अत् स्मृदॄत्वरप्रथम्रदस्तॄस्पशाम्: असस्मरत्, अददरत्, अतत्वरत्, अपप्रथत्, अमम्रदत्, अतस्तरत्, अपस्पशत् (Kāśikā).
 * It bars the इ of 7.4.93 with 7.4.79 and the long vowel of 7.4.94, which ask [governs].
 */
object AtSmrdrtvaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.95",
    text = "अत् स्मृदॄत्वरप्रथम्रदस्तॄस्पशाम्",
    hindiExplanation = "स्मृ, दॄ, त्वर्, प्रथ्, म्रद्, स्तॄ, स्पश् के अभ्यास का स्वर चङ्परक णि में अ ही रहता है: अपप्रथत्, अपस्पशत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740095,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = setOf("स्मृ", "स्मृँ", "दॄ", "ञित्वराँ", "प्रथँ", "म्रदँ", "स्तॄञ्", "स्पशँ")

    fun governs(root: DerivationTerm): Boolean = rootUpadeshaOf(root) in roots

    /** It acts only through the rules that ask it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.4.95 keeps the अ of the abhyāsa.")
}
