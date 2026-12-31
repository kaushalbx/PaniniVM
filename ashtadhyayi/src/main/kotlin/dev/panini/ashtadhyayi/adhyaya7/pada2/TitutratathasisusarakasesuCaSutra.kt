package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.9 तितुत्रतथसिसुसरकसेषु च: nor do ति, तु, त्र, त, थ, सि, सु, सर, क and स: शस्त्र, पत्त्र, पक्त्रि. ति is seen to in 7.2.35, which knows the ग्रहादि.
 */
object TitutratathasisusarakasesuCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.9",
    text = "तितुत्रतथसिसुसरकसेषु च",
    hindiExplanation = "ति, तु, त्र, त, थ, सि, सु, सर, क, स कृत् प्रत्ययों को इट् आगम नहीं होता: दीप्ति, पत्त्र, शस्त्र।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720009,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    fun forbids(ending: DerivationTerm): Boolean = ending.id == "krt" && ending.upadesha in setOf("ष्त्रन्", "क्त्रि", "क्तिच्")

    /** The vārttika तितुत्रतथेष्वग्रहादीनाम्: roots that are seen with इट् before क्तिन्: निगृहीति, उपस्निहिति, निकुचिति, निपठिति. */
    internal fun isGrahadi(upadesha: String) = upadesha.startsWith("ग्रह") || dev.panini.ashtadhyayi.vartika.VartikaSetting.on && listOf("ष्णिह", "स्निह", "कुच", "पठ").any(upadesha::startsWith)

    /** It acts through 7.2.35, which asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.9 forbids the इट्.")
}
