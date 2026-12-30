package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.35 उच्चैस्तरां वा वषट्कारः: the वौषट् of the rite is said higher still, or in one tone. */
object UccaistaramVaVashatkarahSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.35", "उच्चैस्तरां वा वषट्कारः",
    "यज्ञकर्म में वषट्कार विकल्प से उच्चैस्तर होता है।", SutraType.VIBHASHA, SutraAction.ADESHA, SutraRole.Vidhi) {
    private val vashat = setOf("वौषट्", "वषट्")

    override fun matches(context: PathaVakya) = context.says(PathaSense.YAJNAKARMAN) && context.words.any { it in vashat }

    override fun apply(context: PathaVakya) = context.map { word, _, _, _ -> if (context.words[word] in vashat) PathaSvara.UDATTATARA else PathaSvara.EKASHRUTI }
}
