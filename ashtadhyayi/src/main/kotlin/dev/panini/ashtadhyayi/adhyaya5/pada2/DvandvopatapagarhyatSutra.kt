package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.128 द्वन्द्वोपतापगर्ह्यात् प्राणिस्थादिनिः: कटकवलयिन्, शङ्खनूपुरिन्, कुष्ठिन्, किलासिन्, ककुदावर्तिन्. */
object DvandvopatapagarhyatSutra : TaddhitaAffixSutra(
    "5.2.128", "द्वन्द्वोपतापगर्ह्यात् प्राणिस्थादिनिः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115", "5.2.127"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.last() == dev.panini.shiksha.Svara.A && state.says(DerivationalEnvironment.PRANISTHA)
}
