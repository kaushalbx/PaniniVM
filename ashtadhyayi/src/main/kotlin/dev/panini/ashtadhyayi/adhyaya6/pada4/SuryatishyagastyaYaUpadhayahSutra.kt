package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.149 सूर्यतिष्यागस्त्यमत्स्यानां य उपधायाः: its vārttikas narrow it: तिष्य and पुष्य lose the य् before the अण् of an asterism (तैष, पौष). The feminine forms (सौरी, आगस्ती, मत्सी) are not given. */
object SuryatishyagastyaYaUpadhayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.149", text = "सूर्यतिष्यागस्त्यमत्स्यानां य उपधायाः",
    hindiExplanation = "सूर्य, तिष्य, अगस्त्य, मत्स्य के उपधा यकार का लोप होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640149,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.148"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = (state.bhaJunction() ?: beforeNgi(state))?.takeIf {
        it.stem.varnas.takeLast(2) == listOf(Vyanjana.YA, Svara.A) && (it.stem.upadesha in setOf("तिष्य", "पुष्य") && it.affix.upadesha == "अण्" &&
            state.context.requestedMeaning == DerivationalMeaning.NAKSHATRA_KALA ||
            // The vārttikas: सूर्य and अगस्त्य before छ and ङी, also with अण् after them (सौरीय, सौरी, आगस्तीय, आगस्ती), and मत्स्य before ङी (मत्सी).
            it.stem.upadesha in setOf("सूर्य", "सौर्य", "अगस्त्य", "आगस्त्य") && it.affix.upadesha in ngi + "छ" || it.stem.upadesha == "मत्स्य" && it.affix.upadesha in ngi) }

    private fun beforeNgi(state: DerivationState) = state.terms.takeLast(2).takeIf { it.size == 2 && it[1].upadesha in ngi && !it[1].itProcessingPending && state.hasSamjna(it[0], Samjna.BHA) }
        ?.let { (stem, affix) -> TaddhitaJunction(stem, affix) }

    private val ngi = setOf("ङीप्", "ङीष्", "ङीन्")

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.varnas.size - 2, 1, sutra), "6.4.149 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
