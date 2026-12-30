package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.51 लुपि युक्तवद् व्यक्तिवचने: where an affix is lost by लुप् the word has the gender and number of the word it was given to: पञ्चालाः, the land of the Pañcālas; वरणाः, the town by the वरण trees. */
object LupiYuktavatSutra : PrashnaSutra<LupPrashna, Pair<Linga, Vacana>>("1.2.51", "लुपि युक्तवद् व्यक्तिवचने",
    "लुप् होने पर प्रकृति के लिङ्ग और वचन होते हैं।", SutraType.ATIDESHA, SutraAction.ATIDESHA, SutraRole.Atidesha) {
    override fun matches(context: LupPrashna) = !context.qualifier

    override fun apply(context: LupPrashna) = context.linga to context.vacana
}
