package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.105 युष्मद्युपपदे समानाधिकरणे स्थानिन्यपि मध्यमः: the second person where युष्मद् is what the verb says, spoken or not: त्वं पचसि, पचसि. */
object YushmadyupapadeSutra : PrashnaSutra<PurushaPrashna, Purusha>("1.4.105", "युष्मद्युपपदे समानाधिकरणे स्थानिन्यपि मध्यमः",
    "युष्मद् के साथ, चाहे वह न कहा हो, मध्यम पुरुष होता है।", SutraType.NITYA, SutraAction.NIYAMA, SutraRole.Niyama) {
    override fun matches(context: PurushaPrashna) = "युष्मद्" in context.upapadas

    override fun apply(context: PurushaPrashna) = Purusha.MADHYAMA
}
