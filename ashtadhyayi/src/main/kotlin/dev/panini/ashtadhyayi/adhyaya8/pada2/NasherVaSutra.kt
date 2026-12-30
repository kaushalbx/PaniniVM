package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.63 नशेर्वा: at the end of a word नश् may take a कवर्ग sound instead of the ष् of 8.2.36: जीवनक्, जीवनट्. */
object NasherVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.63", text = "नशेर्वा",
    hindiExplanation = "पदान्त में नश् को विकल्प से कवर्ग आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820063,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** नश् with no sound after it. */
    fun governs(context: DerivationState, root: DerivationTerm): Boolean =
        (root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha) == "णशँ" &&
            context.terms.drop(context.terms.indexOf(root) + 1).all { it.varnas.isEmpty() }

    /** श् is aghoṣa and mahāprāṇa, so the कवर्ग sound nearest to it is ख्; 8.2.39 and 8.4.56 then give ग्/क्. */
    fun ku(state: DerivationState, root: DerivationTerm) = DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.KHA), sutra),
        "8.2.63: the pada-final श् of नश् takes a कवर्ग sound (the other option).")

    /** 8.2.36 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "8.2.63 acts through 8.2.36.")
}
