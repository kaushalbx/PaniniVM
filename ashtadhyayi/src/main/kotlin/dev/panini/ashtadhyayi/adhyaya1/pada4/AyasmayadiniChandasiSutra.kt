package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.20 अयस्मयादीनि च्छन्दसि: अयस्मय and the like are right in the Veda, with भ and पद as they need them: अयस्मयम् (भ, so 8.2.66 leaves the स्), स सुष्टुभा स ऋक्वता गणेन (पद for the क्, भ for its not being ग्). */
object AyasmayadiniChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.20", text = "अयस्मयादीनि च्छन्दसि",
    hindiExplanation = "वेद में अयस्मय आदि शब्द साधु होते हैं।",
    type = SutraType.APAVADA, chapter = 1, pada = 4, optional = false, kramaValue = 140020,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val words = mapOf("अयस्" to "अयस्मय", "ऋच्" to "ऋक्वत्")

    /** The word that [stem] makes with मयट् or मतुप् in the Veda. */
    fun word(stem: String, chandas: Boolean): String? = words[stem].takeIf { chandas }

    /** 1.4.17, 1.4.18 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.4.20 acts through 1.4.17, 1.4.18.")
}
