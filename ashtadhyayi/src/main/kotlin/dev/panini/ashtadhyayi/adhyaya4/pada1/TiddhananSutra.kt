package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.shiksha.*
import dev.panini.shiksha.Svara
import dev.panini.core.Linga
import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.sutra.*

/**
 * 4.1.15: feminine ङीप्, not टाप्, after an अ-final stem made with a टित् affix or one of ढ, अण्, अञ्, द्वयसच्, दघ्नच्, मात्रच्, तयप्, ठक्, ठञ्, कञ् and
 * क्वरप्: कुरुचरी, औपगवी, पञ्चतयी, तादृशी. The affix is known from the stem's derivation, not from its spelling.
 */
object TiddhananSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.15", text = "टिड्ढाणञ्द्वयसज्दघ्नञ्मात्रच्तयप्ठक्ठञ्कञ्क्वरपः",
    hindiExplanation = "टित्, ढ, अण्, अञ्, तयप् आदि प्रत्ययान्त अदन्त प्रातिपदिक से स्त्रीत्व में ङीप् होता है, जैसे कुरुचरी, पञ्चतयी।",
    type = SutraType.APAVADA, chapter = 4, pada = 1, optional = false,
    kramaValue = 410015, role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    stage = SutraStage.PRATYAYA_SELECTION,
    blocks = setOf("4.1.4"),
), DerivationSutra {
    private val listed = setOf("ट", "टक्", "ढ", "ढक्", "अण्", "अञ्", "द्वयसच्", "दघ्नच्", "मात्रच्", "तयप्", "ठक्", "ठञ्", "कञ्", "क्वरप्")

    override fun matches(context: DerivationState): Boolean {
        if (context.stage != DerivationStage.INITIAL && context.stage != DerivationStage.PRATYAYA_SELECTED) return false
        if (context.effectiveContext.rupa.linga != Linga.STRI) return false
        val stem = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA } ?: return false
        return stem.varnas.lastOrNull() == Svara.A && stem.sourceSuffixUpadeshas.any { it in listed || it.endsWith("ट्") } &&
            stem.asksFor(Samjna.NIP, context) && !stem.isAjadi() &&
            context.terms.none { it.kind == TermKind.PRATYAYA }
    }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        state = context.copy(
            terms = context.terms + DerivationTerm(
                id = "nip_pratyaya", surface = "ङीप्", kind = TermKind.PRATYAYA,
                upadesha = "ङीप्", createdBySutra = sutra,
                itProcessingPhase = ItProcessingPhase.RAW_UPADESHA,
            ),
            stage = DerivationStage.PRATYAYA_SELECTED,
        ),
        explanation = "4.1.15 introduces ङीप् after a stem in a टित् or listed affix.",
    )
}
