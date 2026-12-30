package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.106 प्लुतावैच इदुतौ: when an ऐ or औ inside a word is pluta, what is drawn out is its इ or उ: ऐ३तिकायन, औ३पमन्यव. */
object PlutavaicaIdutauSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.106", text = "प्लुतावैच इदुतौ",
    hindiExplanation = "ऐ, औ के प्लुत होने पर उनके इ, उ अंश प्लुत होते हैं।",
    type = SutraType.PARIBHASHA, chapter = 8, pada = 2, optional = false, kramaValue = 820106,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The vowel marked by 8.2.86, which is not the last of its word. */
    private fun site(context: DerivationState) = context.samjnas.firstOrNull { mark -> mark.samjna == Samjna.Phono.PLUTA && "@-" in mark.targetId &&
        context.terms.firstOrNull { it.id == mark.targetId.substringBefore("@") }?.let { it.varnas.getOrNull(it.varnas.size - mark.targetId.substringAfter("@-").toInt()) } in setOf(Svara.AI, Svara.AU) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "8.2.106: the इ or उ of the ऐच् is what is drawn out.")
}
