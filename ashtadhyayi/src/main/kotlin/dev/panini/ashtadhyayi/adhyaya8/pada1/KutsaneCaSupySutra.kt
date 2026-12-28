package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.69 कुत्सने च सुप्यगोत्रादौ: प॒च॒ति॒ पूति, प्र॒प॒च॒ति॒ मिथ्या; not पच॑ति गोत्रम्. In the plural it is optional (vārttika): प॒च॒न्ति॒ पूतिः, पच॑न्ति पूतिः (Kāśikā). */
object KutsaneCaSupySutra : VakyaSvaraSutra("8.1.69", "कुत्सने च सुप्यगोत्रादौ",
    "गोत्रादि से भिन्न कुत्सनवाची सुबन्त परे हो तो तिङन्त, गति सहित भी, अनुदात्त होता है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.says(VakyaSense.KRIYA_KUTSANA) && it.kutsanaFollows
    override fun optionalHere(it: VakyaAsk) = it.tin && it.word.vacana == Vacana.BAHUVACANA
}
