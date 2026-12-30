package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.11 अवयवादृतोः: पूर्ववार्षिकम्, अपरवार्षिकम्, पूर्वहैमनम्; of the whole पौर्ववर्षिकम्. */
object AvayavadRtohSutra : UttarapadaVrddhiSutra(
    "7.3.11", "अवयवादृतोः",
    "अवयववाची से पर ऋतुवाची उत्तरपद के आदि अच् को वृद्धि होती है।",
) {
    private val seasons = listOf("वर्षा", "हेमन्त", "हेमन्", "शरद्", "वसन्त", "शिशिर", "ग्रीष्म")

    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = later(stem, seasons)?.takeIf { state.says(AVAYAVA_VACANA) }?.let { MemberVrddhi(it, *LATER) }
}
