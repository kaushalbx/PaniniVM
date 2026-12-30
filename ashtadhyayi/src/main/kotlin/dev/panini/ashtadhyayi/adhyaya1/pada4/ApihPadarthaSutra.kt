package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.96 अपिः पदार्थसम्भावनान्ववसर्गगर्हासमुच्चयेषु: अपि for a word left unsaid, of what one may be able to do, of leave, of blame and of adding: सर्पिषोऽपि स्यात्, अपि सिञ्चेन्मूलकसहस्रम्, अपि सिञ्च, अपि स्तुहि. */
object ApihPadarthaSutra : KarmapravacaniyaSutra("1.4.96", "अपिः पदार्थसम्भावनान्ववसर्गगर्हासमुच्चयेषु",
    "पदार्थ, सम्भावना, अन्ववसर्ग, गर्हा और समुच्चय में अपि कर्मप्रवचनीय होता है।", holds = { it.word == "अपि" && it.means(NipataSense.PADARTHA, NipataSense.SAMBHAVANA, NipataSense.ANVAVASARGA, NipataSense.GARHA, NipataSense.SAMUCCAYA) })
