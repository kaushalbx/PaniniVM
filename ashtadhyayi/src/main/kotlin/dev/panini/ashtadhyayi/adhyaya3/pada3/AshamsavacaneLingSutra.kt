package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.134 आशंसावचने लिङ्: आशंसे युक्तोऽधीयीय; also with क्षिप्रम्: आशंसे क्षिप्रमधीयीय. */
object AshamsavacaneLingSutra : LakaraSutra(
    "3.3.134", "आशंसावचने लिङ्",
    "आशंसावाचक शब्द के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.beside(LakaraUpapada.ASHAMSA_VACANA)
}
