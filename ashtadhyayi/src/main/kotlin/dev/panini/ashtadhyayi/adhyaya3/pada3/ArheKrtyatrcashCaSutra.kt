package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.169 अर्हे कृत्यतृचश्च: भवता खलु कन्या वोढव्या, वाह्या, वहनीया; भवान् खलु कन्याया वोढा; भवान् खलु कन्यां वहेत्. */
object ArheKrtyatrcashCaSutra : LakaraSutra(
    "3.3.169", "अर्हे कृत्यतृचश्च",
    "योग्य कर्ता में कृत्य, तृच् और लिङ् होते हैं।",
    setOf(Lakara.LING), krts = setOf("तव्यत्", "अनीयर्", "यत्", "ण्यत्", "क्यप्", "तृच्"),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.ARHA)
}
