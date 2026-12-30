package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.1.40 क्त्वातोसुन्कसुनः: and so is a word in क्त्वा, तोसुन् or कसुन्: कृत्वा, उदेतोः, विसृपः. */
object KtvatosunkasunahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.40", text = "क्त्वातोसुन्कसुनः",
    hindiExplanation = "क्त्वा, तोसुन् और कसुन् वाले शब्द अव्यय होते हैं।",
    type = SutraType.SAMJNA, chapter = 1, pada = 1, optional = false, kramaValue = 110040,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(affix: KrtAffix) = affix in setOf(KrtAffix.KTVA, KrtAffix.LYAP) || affix.upadesha in setOf("तोसुन्", "कसुन्")

    /** An indeclinable by this or by 1.1.39. */
    fun isAvyaya(affix: KrtAffix) = names(affix) || KrnMejantahSutra.names(affix)

    /** 2.4.82 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.1.40 acts through 2.4.82.")
}
