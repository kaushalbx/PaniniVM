package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.95 ह्लादो निष्ठायाम्: प्रह्लन्नः, प्रह्लन्नवान्; and before क्तिन् too: प्रह्लत्तिः. */
object HladoNishthayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.95", text = "ह्लादो निष्ठायाम्",
    hindiExplanation = "निष्ठा परे ह्लाद् की उपधा ह्रस्व होती है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640095,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** The root and the kṛt affix right after it. */
    private fun site(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && root.id != "abhyasa" && !affix.itProcessingPending && root.varnas == "ह्लाद्".toVarnas() && affix.upadesha in setOf("क्त", "क्तवतुँ", "क्तिन्") }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(site(context)).first.id, 2, listOf(Svara.A), sutra), "6.4.95 shortens ह्लाद् before the niṣṭhā.")
}
