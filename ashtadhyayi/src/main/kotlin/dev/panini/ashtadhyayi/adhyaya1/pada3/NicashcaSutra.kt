package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.PARARTHA

/** 1.3.74 णिचश्च: कटं कारयते; कटं कारयति परस्य. */
object NicashcaSutra : GeneralPadaSutra("1.3.74", "णिचश्च",
    "ण्यन्त से, क्रिया का फल कर्ता को मिले तो, आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    private val causativeParasmaipada by lazy { listOf(BudhayudhanashajanenprudrusrubhyoNehSutra, NigaranacalanarthebhyashcaSutra, AnavakarmakaccittavatkartrkatSutra) }

    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.sanadi.lastOrNull() == "णिच्" && !c.says(PARARTHA) && causativeParasmaipada.none { it.matches(c) } }
}
