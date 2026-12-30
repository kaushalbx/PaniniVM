package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.31 आयादय आर्धधातुके वा: गोप्ता, गोपायिता; अर्तिता, ऋतीयिता; कमिता, कामयिता. 3.1.28, 3.1.29 and 3.1.30 ask it whether their affix may be left out. */
object AyadayaArdhadhatukeVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.31", text = "आयादय आर्धधातुके वा",
    hindiExplanation = "आर्धधातुक की विवक्षा में आय, ईयङ्, णिङ् विकल्प से होते हैं।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310031,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val ayadiOptionalLakaras = setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG)

    fun leavesOpen(state: DerivationState): Boolean = state.isBhavaKarman() || (state.effectiveContext.requestedKrt.isNotEmpty() && !state.terms.last().isShitKrt()) || "सन्" in state.effectiveContext.requestedSanadi || state.effectiveContext.rupa.lakara in ayadiOptionalLakaras || state.effectiveContext.isAshirling

    /** It acts through the sūtras that give the affixes. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "3.1.31 leaves the affix open.")
}
