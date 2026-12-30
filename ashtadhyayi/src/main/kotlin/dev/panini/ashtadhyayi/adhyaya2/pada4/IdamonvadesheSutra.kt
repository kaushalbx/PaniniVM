package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.32 इदमोऽन्वादेशेऽशनुदात्तस्तृतीयादौ: in repeated mention इदम् gives an unaccented अ before the third case and those after it: आभ्याम्, अस्मै, अस्य. The form is that of इदम् by 7.2.113; what differs is that it has no accent, and that इमक (with अकच्) gives it too. */
object IdamonvadesheSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.32", text = "इदमोऽन्वादेशेऽशनुदात्तस्तृतीयादौ",
    hindiExplanation = "अन्वादेश में तृतीयादि विभक्ति परे इदम् के स्थान पर अनुदात्त अश् होता है।",
    type = SutraType.APAVADA, chapter = 2, pada = 4, optional = false, kramaValue = 240032,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun stem(context: DerivationState): DerivationTerm? {
        if (!context.says(DerivationalEnvironment.ANVADESHA) || context.context.rupa.vibhakti == null) return null
        val stem = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA } ?: return null
        return stem.takeIf { stem.upadesha == "इदम्" && context.context.rupa.vibhakti !in setOf(Vibhakti.PRATHAMA, Vibhakti.DVITIYA) && !DvitiyataussvenahSutra.takesEna(context) && sutra !in context.appliedSutras }
    }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTerm(stem.id, stem.copy(establishedBySutras = stem.establishedBySutras + sutra)), "2.4.32: the अ that 7.2.102 and 7.2.113 leave of इदम् is, in repeated mention, अश्, without an accent.")
    }
}
