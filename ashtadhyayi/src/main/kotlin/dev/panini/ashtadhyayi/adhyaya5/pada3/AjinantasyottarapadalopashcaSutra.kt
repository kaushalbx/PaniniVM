package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.3.82 अजिनान्तस्योत्तरपदलोपश्च: व्याघ्रक, सिंहक, of one named व्याघ्राजिन or सिंहाजिन. */
object AjinantasyottarapadalopashcaSutra : TaddhitaAffixSutra(
    "5.3.82", "अजिनान्तस्योत्तरपदलोपश्च",
    "अजिन अन्त वाले मनुष्यनाम से कन् और अजिन का लोप होता है।",
    setOf(DerivationalMeaning.ANUKAMPA, DerivationalMeaning.NITI), listOf("कन्"), blocks = setOf("5.3.78", "5.3.79"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.MANUSHYA_NAMAN) && stem.varnas.size > 6 && stem.varnas.takeLast(4) == "जिन".toVarnas() &&
        stem.varnas[stem.varnas.size - 5] == Svara.AA

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemGains(stem, Svara.A, dropping = 5)
}
