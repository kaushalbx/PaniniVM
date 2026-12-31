package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.16 सिति च: भवदीय: before an affix with स् as its marker (छस्, घस्) the stem is a pada and not a bha. */
object SitiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.16", text = "सिति च",
    hindiExplanation = "सित् प्रत्यय परे होने पर पूर्व की पद संज्ञा होती है।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = false, kramaValue = 140016,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, stage = SutraStage.ANGAKARYA, blocks = setOf("1.4.18"),
), DerivationSutra {
    val sit = setOf("छस्", "घस्", "युस्", "यस्", "णस्")

    override fun matches(context: DerivationState): Boolean {
        val affix = context.terms.last()
        val stem = context.terms.getOrNull(context.terms.size - 2) ?: return false
        return affix.upadesha in sit && affix.itProcessingPhase == ItProcessingPhase.PROCESSED && stem.kind == TermKind.PRATIPADIKA && !context.hasSamjna(stem, Samjna.PADA)
    }

    override fun apply(context: DerivationState): DerivationChange = context.terms[context.terms.size - 2].let { stem ->
        DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(stem.id, Samjna.PADA))), "1.4.16 makes ${stem.surface} a pada before a सित् affix.")
    }
}
