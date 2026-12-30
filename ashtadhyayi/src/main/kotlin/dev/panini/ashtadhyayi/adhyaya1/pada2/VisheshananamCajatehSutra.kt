package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.52 विशेषणानां चाजातेः: and so have the words that describe it, unless they name a kind: पञ्चाला रमणीया बह्वन्नाः; but पञ्चाला जनपदः. */
object VisheshananamCajatehSutra : PrashnaSutra<LupPrashna, Pair<Linga, Vacana>>("1.2.52", "विशेषणानां चाजातेः",
    "उसके विशेषणों के भी, जाति को छोड़कर।", SutraType.ATIDESHA, SutraAction.ATIDESHA, SutraRole.Atidesha) {
    override fun matches(context: LupPrashna) = context.qualifier && !context.jati

    override fun apply(context: LupPrashna) = context.linga to context.vacana
}
