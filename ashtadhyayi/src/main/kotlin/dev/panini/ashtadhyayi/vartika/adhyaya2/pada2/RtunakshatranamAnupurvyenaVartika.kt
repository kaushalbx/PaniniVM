package dev.panini.ashtadhyayi.vartika.adhyaya2.pada2

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 2.2.34: हेमन्तशिशिरवसन्ताः, चित्रास्वाती, कृत्तिकारोहिण्यौ; but ग्रीष्मवसन्तौ by the number of vowels. */
object RtunakshatranamAnupurvyenaVartika : SamasaVidhiSutra(
    "vartika:2.2.34:rtunakshatranam", "ऋतुनक्षत्राणामानुपूर्व्येण समानाक्षराणां पूर्वनिपातो वक्तव्यः",
    "समान स्वर वाले ऋतु और नक्षत्र अपने क्रम से रखे जाते हैं।",
    setOf(SamasaType.DVANDVA), priority = 60,
) {
    private val rounds = listOf(listOf("वसन्त", "ग्रीष्म", "वर्षा", "शरद्", "हेमन्त", "शिशिर"),
        listOf("अश्विनी", "भरणी", "कृत्तिका", "रोहिणी", "मृगशिरस्", "आर्द्रा", "पुनर्वसु", "पुष्य", "आश्लेषा", "मघा", "पूर्वफल्गुनी", "उत्तरफल्गुनी", "हस्त", "चित्रा", "स्वाति", "विशाखा", "अनुराधा", "ज्येष्ठा", "मूल",
            "पूर्वाषाढा", "उत्तराषाढा", "श्रवण", "धनिष्ठा", "शतभिषज्", "पूर्वभाद्रपदा", "उत्तरभाद्रपदा", "रेवती"))

    /** The members in their order in the year or the sky, beginning where they follow on one another: शिशिर comes before वसन्त. */
    fun ordered(context: SamasaRuleContext): List<SamasaPada>? {
        if (context.samasaType != SamasaType.DVANDVA || context.padas.map { pada -> pada.varnas.count { it is Svara } }.distinct().size != 1) return null
        val round = rounds.firstOrNull { round -> context.padas.all { it.upadesha in round } } ?: return null
        val sorted = context.padas.sortedBy { round.indexOf(it.upadesha) }
        return sorted.indices.map { start -> sorted.drop(start) + sorted.take(start) }
            .minByOrNull { (round.indexOf(it.last().upadesha) - round.indexOf(it.first().upadesha) + round.size) % round.size }
    }

    override fun applies(context: SamasaRuleContext) = ordered(context) != null
}
