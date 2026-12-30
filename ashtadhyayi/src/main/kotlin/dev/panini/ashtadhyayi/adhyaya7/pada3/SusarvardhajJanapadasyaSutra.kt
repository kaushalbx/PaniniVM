package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.12 सुसर्वार्धाज्जनपदस्य: सुपाञ्चालकः, सर्वपाञ्चालकः, अर्धपाञ्चालकः. */
object SusarvardhajJanapadasyaSutra : UttarapadaVrddhiSutra(
    "7.3.12", "सुसर्वार्धाज्जनपदस्य",
    "सु, सर्व, अर्ध से पर जनपदवाची उत्तरपद के आदि अच् को वृद्धि होती है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = after(stem, listOf("सु", "सर्व", "अर्ध"))?.takeIf { state.says(JANAPADA_DESHA) }?.let { MemberVrddhi(it, *LATER) }
}
