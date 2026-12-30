package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.94 सुः पूजायाम्: सु of praise, so that 8.3.65 does not act: सु सिक्तं भवता; but सुषिक्तं किं तवात्र. */
object SuhPujayamSutra : KarmapravacaniyaSutra("1.4.94", "सुः पूजायाम्",
    "पूजा अर्थ में सु कर्मप्रवचनीय होता है।", holds = { it.word == "सु" && it.means(NipataSense.PUJA) })
