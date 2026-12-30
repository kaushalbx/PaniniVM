package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext

/** 1.3.15 न गतिहिंसार्थेभ्यः: व्यतिगच्छन्ति, व्यतिघ्नन्ति; by the vārttikas व्यतिहसन्ति too, but संप्रहरन्ते, संविवहन्ते. */
object NaGatihimsarthebhyahSutra : PadaSutra("1.3.15", "न गतिहिंसार्थेभ्यः",
    "गति और हिंसा अर्थ वाले धातुओं से कर्मव्यतिहार में आत्मनेपद नहीं होता।", emptySet(), action = dev.panini.sutra.SutraAction.NISHEDHA) {
    /** हसादि: हस्, जल्प्, पठ्. */
    private val hasadi = setOf("01.0822", "01.0464", "01.0381")
    private val hrVah = setOf("01.1046", "01.1159")

    /** Whether it holds back the rule before it. */
    fun bars(c: PadaRuleContext): Boolean = c.dhatu.id !in hrVah && (c.dhatu.id in hasadi || c.dhatu.artha.let { "गति" in it || "गतौ" in it || "हिंसा" in it })

    override fun matches(context: PadaRuleContext): Boolean = false
}
