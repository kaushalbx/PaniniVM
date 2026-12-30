package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.2 क्रियासमभिहारे लोट् लोटो हिस्वौ वा च तध्वमोः: लुनीहि लुनीहीत्येवायं लुनाति; अधीष्वाधीष्वेत्येवायमधीते. */
object KriyasamabhihareLotSutra : LakaraSutra(
    "3.4.2", "क्रियासमभिहारे लोट् लोटो हिस्वौ वा च तध्वमोः",
    "क्रिया के बार-बार या अतिशय होने पर सब कालों में लोट् होता है, जिसके स्थान पर हि, स्व आते हैं; त, ध्वम् के स्थान पर विकल्प से।",
    setOf(Lakara.LOT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.SAMABHIHARA)

    /** हि and स्व for every person and number; त and ध्वम् may keep their own. */
    override fun apply(context: LakaraAsk) = LakaraGift(lakaras, anyPerson = true, anuprayoga = YathavidhyanuprayogahSutra.follows)
}
