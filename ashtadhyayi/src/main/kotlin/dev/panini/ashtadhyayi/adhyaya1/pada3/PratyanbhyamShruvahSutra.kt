package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Upasarga

/** 1.3.59 प्रत्याङ्भ्यां श्रुवः: प्रतिशुश्रूषति, आशुश्रूषति. */
object PratyanbhyamShruvahSutra : PadaSutra("1.3.59", "प्रत्याङ्भ्यां श्रुवः",
    "प्रति और आङ् पूर्वक सन्नन्त श्रु से आत्मनेपद नहीं होता।", emptySet(), action = dev.panini.sutra.SutraAction.NISHEDHA) {
    /** Whether it holds back the rule before it. */
    fun bars(c: PadaRuleContext): Boolean = c.dhatu.id == "01.1092" && c.upasargas.lastOrNull() in setOf(Upasarga.PRATI, Upasarga.ANG)

    override fun matches(context: PadaRuleContext): Boolean = false
}
