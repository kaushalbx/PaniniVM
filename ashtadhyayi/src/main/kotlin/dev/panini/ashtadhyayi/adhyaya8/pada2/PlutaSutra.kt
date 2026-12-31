package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.AccentType

/** A sūtra of 8.2.83–8.2.105 that makes a vowel pluta. It is udātta by the heading 8.2.82, anudātta in 8.2.100–8.2.102 and svarita in 8.2.103–8.2.105. */
interface PlutaSutra {
    val plutaSvara: AccentType get() = AccentType.UDATTA
}
