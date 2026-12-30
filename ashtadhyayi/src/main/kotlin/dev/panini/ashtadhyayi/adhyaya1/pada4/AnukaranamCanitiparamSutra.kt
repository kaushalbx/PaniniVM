package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.62 अनुकरणं चानितिपरम्: a sound imitated is a गति, unless इति follows it: खाट्कृत्य; but खाडिति कृत्वा. */
object AnukaranamCanitiparamSutra : GatiSamjnaSutra("1.4.62", "अनुकरणं चानितिपरम्",
    "इति परे न हो तो अनुकरण शब्द गति होता है।", holds = { it.means(NipataSense.ANUKARANA) && !it.means(NipataSense.ITIPARA) })
