package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.73 ग्राम्यपशुसङ्घेष्वतरुणेषु स्त्री: in a herd of village animals, not young ones, the feminine stays: गाव इमाः, अजा इमाः; but अश्वा इमे, for the vārttika leaves out the one-hoofed. */
object GramyapashusanghesvSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.73", "ग्राम्यपशुसङ्घेष्वतरुणेषु स्त्री",
    "ग्राम्य पशुओं के सङ्घ में, यदि वे तरुण न हों, स्त्री शेष रहती है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = SahaSense.GRAMYA_PASHU_SANGHA in context.senses && SahaSense.TARUNA !in context.senses && SahaSense.EKASHAPHA !in context.senses && context.sameBase && context.lingas == setOf(Linga.PUMS, Linga.STRI)

    override fun apply(context: SahaVacana) = context.padas.first { it.linga == Linga.STRI }.let { Shesha(it.stem, it.linga, affix = it.affix) }
}
