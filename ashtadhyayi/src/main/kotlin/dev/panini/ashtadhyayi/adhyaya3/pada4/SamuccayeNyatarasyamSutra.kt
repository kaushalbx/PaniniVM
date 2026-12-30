package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.3 समुच्चयेऽन्यतरस्याम्: भ्राष्ट्रमट मठमट खदूरमटेत्येवायमटति; or भ्राष्ट्रमटति मठमटति. */
object SamuccayeNyatarasyamSutra : LakaraSutra(
    "3.4.3", "समुच्चयेऽन्यतरस्याम्",
    "अनेक क्रियाओं के समुच्चय में लोट् विकल्प से होता है, जिसके स्थान पर हि, स्व आते हैं।",
    setOf(Lakara.LOT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.SAMUCCAYA)

    /** हि and स्व for every person and number; त and ध्वम् may keep their own. */
    override fun apply(context: LakaraAsk) = LakaraGift(lakaras, anyPerson = true, anuprayoga = SamuccayeSamanyavacanasyaSutra.follows)
}
