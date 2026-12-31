package dev.panini.ashtadhyayi.vartika.adhyaya8.pada2

import dev.panini.derivation.DerivationalEnvironment

/** Vārttika on 8.2.18: as a name or in the Veda कपिरक/कपिलक, रोमन्/लोमन्, पांशुर/पांशुल, कर्मन्/कल्मन्, शुक्र/शुक्ल. */
object KapilakadinamVartika : LatvaVartika(
    "kapilakadi", "कपिलकादीनां संज्ञाछन्दसोर्वा रो लमापद्यते",
    "संज्ञा और छन्द में कपिरक आदि के र् को विकल्प से ल् होता है।",
    setOf(DerivationalEnvironment.SAMJNA, DerivationalEnvironment.CHANDAS), setOf("कपिरक", "रोमन्", "पांशुर", "कर्मन्", "शुक्र"),
)
