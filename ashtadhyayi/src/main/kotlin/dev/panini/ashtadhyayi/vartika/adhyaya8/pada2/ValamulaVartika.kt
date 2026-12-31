package dev.panini.ashtadhyayi.vartika.adhyaya8.pada2

import dev.panini.derivation.DerivationalEnvironment

/** Vārttika on 8.2.18: वार/वाल, मूर/मूल, रघु/लघु, असुर/असुल, अरम्/अलम्, अङ्गुरि/अङ्गुलि, where the speaker allows the exchange. */
object ValamulaVartika : LatvaVartika(
    "vala-mula", "वालमूललघ्वसुरालमङ्गुलीनां वा रो लमापद्यते",
    "वार, मूर, रघु, असुर, अरम्, अङ्गुरि के र् को विकल्प से ल् होता है।",
    setOf(DerivationalEnvironment.RALAYOR_VIKALPA), setOf("वार", "मूर", "रघु", "असुर", "अरम्", "अङ्गुरि"),
)
