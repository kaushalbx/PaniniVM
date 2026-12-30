package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.74 ससूवेति निगमे: in the Veda षूङ् has अ in its abhyāsa and व् before the ending of लिट् parasmaipada: ससूव. */
object SasuvetiNigameSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.74", text = "ससूवेति निगमे",
    hindiExplanation = "वेद में षूङ् के लिट् में ससूव निपातित है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740074,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.115", "6.4.77", "7.4.59"),
), DerivationSutra {
    private fun site(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LIT || "3.4.82" !in context.appliedSutras) return null
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" && it.varnas.lastOrNull() in setOf(Svara.U, Svara.UU) } ?: return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "02.0025" && it.varnas.lastOrNull() == Svara.UU } ?: return null
        return (abhyasa to root).takeIf { context.samjnas.any { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA } }
    }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).let { (abhyasa, root) -> context.replaceTermVarna(abhyasa.id, abhyasa.varnas.lastIndex, listOf(Svara.A), sutra).replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Svara.UU, Vyanjana.VA), mapOf(0 to 0), sutra) }, "7.4.74 gives ससूव its अ and its वुक्.")
}
