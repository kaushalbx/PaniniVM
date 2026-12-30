package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.42 तत्पुरुषः समानाधिकरणः कर्मधारयः: a tatpuruṣa whose members name one thing is a कर्मधारय: परमराज्यम्, पाचकवृन्दारिका. */
object TatpurushahSamanadhikaranahSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.42", text = "तत्पुरुषः समानाधिकरणः कर्मधारयः",
    hindiExplanation = "समानाधिकरण तत्पुरुष कर्मधारय होता है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 2, optional = false, kramaValue = 120042,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(context: dev.panini.analysis.SamasaRuleContext) = context.samasaType == SamasaType.KARMADHARAYA ||
        context.samasaType == SamasaType.TATPURUSA && context.padas.size > 1 && context.padas.all { it.vibhakti == Vibhakti.PRATHAMA } && context.padas.first().upadesha !in setOf("कु", "सु", "अति", "प्र", "दुस्", "निस्")

    /** 6.3.42, 6.2.46 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.42 acts through 6.3.42, 6.2.46.")
}
