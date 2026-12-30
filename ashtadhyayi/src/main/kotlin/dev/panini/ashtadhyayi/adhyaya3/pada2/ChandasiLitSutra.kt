package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.105 छन्दसि लिट्: अहं सूर्यमुभयतो ददर्श. */
object ChandasiLitSutra : LakaraSutra(
    "3.2.105", "छन्दसि लिट्",
    "वेद में भूतसामान्य में लिट् होता है।",
    setOf(Lakara.LIT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.veda && ask.past
}
