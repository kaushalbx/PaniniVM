package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.172 शकि लिङ् च: भवान् खलु भारं वहेत्, भवता खलु भारो वोढव्यः, वहनीयः, वाह्यः. */
object ShakiLingCaSutra : LakaraSutra(
    "3.3.172", "शकि लिङ् च",
    "सामर्थ्य अर्थ में लिङ् और कृत्य होते हैं।",
    setOf(Lakara.LING), krts = setOf("तव्यत्", "अनीयर्", "यत्", "ण्यत्", "क्यप्"),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.SHAKTI)
}
