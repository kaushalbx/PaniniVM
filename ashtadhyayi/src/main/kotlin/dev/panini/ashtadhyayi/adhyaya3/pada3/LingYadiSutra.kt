package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.168 लिङ् यदि: कालो यद् भुञ्जीत भवान्, समयो यद् भुञ्जीत भवान्. */
object LingYadiSutra : LakaraSutra(
    "3.3.168", "लिङ् यदि",
    "काल, समय, वेला और यद् के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.beside(LakaraUpapada.KALA_SAMAYA) && ask.beside("यद्")
}
