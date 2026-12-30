package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.74 त्यदादीनि च: so are त्यद् and the like: त्यदीयम्, तदीयम्, त्वदीयम्. */
object TyadadiniCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.74", text = "त्यदादीनि च",
    hindiExplanation = "त्यद् आदि भी वृद्ध होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110074,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val tyadadi = setOf("त्यद्", "तद्", "यद्", "एतद्", "इदम्", "अदस्", "एक", "द्वि", "युष्मद्", "अस्मद्", "भवत्", "किम्")

    fun names(stem: String) = stem in tyadadi

    /** 4.2.114 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.74 acts through 4.2.114.")
}
