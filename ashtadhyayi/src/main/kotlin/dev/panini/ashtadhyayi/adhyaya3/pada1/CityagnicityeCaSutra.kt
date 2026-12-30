package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.132 चित्याग्निचित्ये च: चित्योऽग्निः; अग्निचयनमग्निचित्या; otherwise चेयम्. */
object CityagnicityeCaSutra : KrtAffixSutra(
    "3.1.132", "चित्याग्निचित्ये च",
    "अग्नि अर्थ में चित्य और अग्निचित्या निपातित हैं।",
    senses = setOf(DerivationalMeaning.KRTYA, DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("य"),
) {
    override fun applies(it: KrtAsk) = it.root("चि") && it.pres.isEmpty() && if (it.meaning == DerivationalMeaning.KRTYA) it.says(DerivationalEnvironment.AGNI_AKHYA) else it.up("अग्नि")
    override fun readyForm(ask: KrtAsk) = if (ask.meaning == DerivationalMeaning.KRTYA) "चित्य" else "अग्निचित्या"
}
