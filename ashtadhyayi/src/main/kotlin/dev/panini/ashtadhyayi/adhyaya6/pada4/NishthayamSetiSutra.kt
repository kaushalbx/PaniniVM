package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.52 निष्ठायां सेटि: कारितम्, हारितम्, गणितम्, लक्षितम्; without इट् it stays: संज्ञपितः पशुः. */
object NishthayamSetiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.52", text = "निष्ठायां सेटि",
    hindiExplanation = "इट् सहित निष्ठा परे णि का लोप होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640052,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "6.1.77", "6.1.78", "6.1.101", "6.4.77", "6.4.82", "6.4.51"),
), DerivationSutra {
    private fun site(context: DerivationState): DerivationTerm? {
        val at = context.terms.indexOfFirst { (it.matchesAffix(SanadiAffix.NIC) || it.upadesha == "णिङ्") && it.varnas == listOf(Svara.I) }
        return context.terms.getOrNull(at)?.takeIf { context.terms.getOrNull(at + 1)?.let { next -> next.id == "it-agama" && !next.itProcessingPending } == true &&
            context.terms.last().upadesha in setOf("क्त", "क्तवतुँ") }
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.removeTerm(requireNotNull(site(context)).id, sutra), "6.4.52 drops णि before a niṣṭhā with इट्.")
}
