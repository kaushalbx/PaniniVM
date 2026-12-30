package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.26 रलो व्युपधाद्धलादेः संश्च: द्युतित्वा, द्योतित्वा; लिखित्वा, लेखित्वा; लिलिखिषति, लिलेखिषति; but देवित्वा, एषित्वा. */
object RaloVyupadhaddhaladehSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.26", text = "रलो व्युपधाद्धलादेः संश्च",
    hindiExplanation = "इ, उ उपधा वाले हलादि रलन्त धातु से पर सेट् क्त्वा और सन् विकल्प से कित् होते हैं।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 2, optional = false, kramaValue = 120026,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(root: DerivationTerm): Boolean {
        val v = root.varnas
        return v.first() is Vyanjana && v.getOrNull(v.lastIndex - 1) in setOf(Svara.I, Svara.U) && v.last() !in setOf(Vyanjana.YA, Vyanjana.VA)
    }

    /** 7.3.86, which gives both forms asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.26 acts through 7.3.86, which gives both forms.")
}
