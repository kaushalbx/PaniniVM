package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.72 विभाषा कृञि: with कृ that is an option: तिरस्कृत्य, तिरः कृत्वा. */
object VibhashaKrnyiSutra : GatiSamjnaSutra("1.4.72", "विभाषा कृञि",
    "कृ के साथ वह विकल्प से।", vibhasha = true, isKrOnly = true, holds = { it.word == "तिरस्" && it.means(NipataSense.ANTARDHI) })
