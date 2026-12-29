package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.89: य् for the last sound before a vowel-initial ending that has no substitute: त्वया, मयि, आवयोः.
 */
object YoAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.89",
    text = "योऽचि",
    hindiExplanation = "आदेशरहित अजादि विभक्ति परे युष्मद् और अस्मद् के अन्त्य को य् आदेश होता है: त्वया, मयि।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720089,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val sups = setOf(SupAffix.TA, SupAffix.OS_6, SupAffix.OS_7, SupAffix.NGI)

    override fun matches(context: DerivationState): Boolean {
        val (stem, suffix) = context.personalPronounBeforeSup() ?: return false
        return stem.varnas.lastOrNull() == Vyanjana.DA && stem.pendingBaseComposition == null && suffix.sourceSupAffix in sups && suffix.varnas.firstOrNull() is Svara
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.lastIndex - 1]
        return DerivationChange(context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.YA), sutra).copy(stage = DerivationStage.ANGAKARYA),
            "7.2.89 puts य् for the last sound of the pronoun before a vowel.")
    }
}
