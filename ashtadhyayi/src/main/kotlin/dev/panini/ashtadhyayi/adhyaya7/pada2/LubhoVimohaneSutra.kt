package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.54 लुभो विमोहने: विलुभिताः केशाः, लुभित्वा, लोभित्वा; the लुभ् of the sixth gaṇa is the one that has this sense. Elsewhere लुब्धो वृषलः. */
object LubhoVimohaneSutra : NisthaItSutra(
    "7.2.54", "लुभो विमोहने", "व्याकुल करने अर्थ में लुभ् से पर क्त्वा और निष्ठा को इट् होता है।",
    listOf(
        ItCase(setOf("06.0025"), affixes = setOf(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA), it = true),
    ),
)
