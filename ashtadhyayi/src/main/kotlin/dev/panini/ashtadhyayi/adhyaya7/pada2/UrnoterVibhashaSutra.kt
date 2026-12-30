package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.6 ऊर्णोतेर्विभाषा: प्रौर्णवीत्, प्रौर्णावीत्; and with the ṅit of 1.2.3 प्रौर्णुवीत्. */
object UrnoterVibhashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.6", text = "ऊर्णोतेर्विभाषा",
    hindiExplanation = "ऊर्णु को इडादि सिच् परे विकल्प से वृद्धि नहीं होती।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = true, kramaValue = 720006,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.1"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && SiciVrddhihParasmaipadesuSutra.gives(context) && sicLocus(context)?.dhatu?.sourceDhatuId == "02.0034"

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "7.2.6 withholds the vṛddhi of 7.2.1.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.2.6 declined.", applied = false))
}
