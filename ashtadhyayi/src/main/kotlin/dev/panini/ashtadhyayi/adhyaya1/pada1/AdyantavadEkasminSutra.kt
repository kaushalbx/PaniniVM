package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.21 आद्यन्तवदेकस्मिन्: what stands alone is both first and last: कर्तव्यम् has the first of its affix accented, and औपगवम् too, whose affix is अ alone; आभ्याम् is lengthened as वृक्षाभ्याम्. */
object AdyantavadEkasminSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.21", text = "आद्यन्तवदेकस्मिन्",
    hindiExplanation = "अकेले में भी आदि और अन्त के कार्य होते हैं।",
    type = SutraType.ATIDESHA, chapter = 1, pada = 1, optional = false, kramaValue = 110021,
    role = SutraRole.Atidesha, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun isFirst(at: Int) = at == 0
    fun isLast(at: Int, size: Int) = at == size - 1
    /** The one sound is both. */
    fun holds(size: Int) = size == 1 && isFirst(0) && isLast(0, size)

    /** 3.1.3, 7.3.102 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.21 acts through 3.1.3, 7.3.102.")
}
