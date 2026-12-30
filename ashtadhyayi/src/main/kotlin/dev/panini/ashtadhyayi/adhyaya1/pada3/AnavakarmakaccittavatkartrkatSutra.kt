package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.CITTAVAT_KARTR

/** 1.3.88 अणावकर्मकाच्चित्तवत्कर्तृकात्: आसयति देवदत्तम्, शाययति देवदत्तम्; शोषयते व्रीहीनातपः. */
object AnavakarmakaccittavatkartrkatSutra : GeneralPadaSutra("1.3.88", "अणावकर्मकाच्चित्तवत्कर्तृकात्",
    "अण्यन्त अवस्था में अकर्मक और चेतन कर्ता वाले धातु के ण्यन्त से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.sanadi == listOf("णिच्") && c.dhatu.karmatva == dev.panini.shiksha.Karmatva.AKARMAKA && c.says(CITTAVAT_KARTR) && !NaPadamyanyamanyasaparimuharucinrtivadavasahSutra.bars(c) }
}
