package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.163 प्रैषातिसर्गप्राप्तकालेषु कृत्याश्च: भवता कटः करणीयः, कर्तव्यः, कृत्यः, कार्यः; करोतु कटं भवान्. */
object PraishatisargaSutra : LakaraSutra(
    "3.3.163", "प्रैषातिसर्गप्राप्तकालेषु कृत्याश्च",
    "प्रेरणा, अनुमति और अवसर में कृत्य प्रत्यय और लोट् होते हैं।",
    setOf(Lakara.LOT), krts = setOf("तव्यत्", "अनीयर्", "यत्", "ण्यत्", "क्यप्"),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.PRAISHA)
}
