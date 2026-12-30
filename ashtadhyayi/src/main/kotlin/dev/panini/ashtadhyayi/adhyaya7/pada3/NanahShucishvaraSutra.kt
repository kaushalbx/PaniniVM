package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.30 नञः शुचीश्वरक्षेत्रज्ञकुशलनिपुणानाम्: आशौचम्, अशौचम्; आनैश्वर्यम्, अनैश्वर्यम्; आक्षैत्रज्ञ्यम्, अक्षैत्रज्ञ्यम्; आकौशलम्, अकौशलम्; आनैपुणम्, अनैपुणम्. */
object NanahShucishvaraSutra : UttarapadaVrddhiSutra(
    "7.3.30", "नञः शुचीश्वरक्षेत्रज्ञकुशलनिपुणानाम्",
    "नञ् से पर शुचि, ईश्वर, क्षेत्रज्ञ, कुशल, निपुण को वृद्धि होती है, पूर्वपद को विकल्प से।",
) {
    private val words = mapOf("अशुचि" to 1, "अनीश्वर" to 2, "अक्षेत्रज्ञ" to 1, "अकुशल" to 1, "अनिपुण" to 1).mapKeys { it.key.toVarnas() }

    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = words[stem]?.let { MemberVrddhi(it, *FIRST_OPTIONAL) }
}
