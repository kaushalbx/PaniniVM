package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.31 यथातथयथापुरयोः पर्यायेण: आयथातथ्यम्, अयाथातथ्यम्; आयथापुर्यम्, अयाथापुर्यम्. */
object YathatathayathapurayohSutra : UttarapadaVrddhiSutra(
    "7.3.31", "यथातथयथापुरयोः पर्यायेण",
    "नञ् से पर यथातथ, यथापुर में बारी-बारी से पूर्वपद और उत्तरपद को वृद्धि होती है।",
) {
    private val words = listOf("अयथातथ", "अयथापुर").map { it.toVarnas() }

    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = if (stem in words) MemberVrddhi(1, true to false, false to true) else null
}
