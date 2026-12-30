package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.23 नोपधात्थफान्ताद्वा: ग्रथित्वा, ग्रन्थित्वा; श्रथित्वा, श्रन्थित्वा; गुफित्वा, गुम्फित्वा. */
object NopadhatThaphantadVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.23", text = "नोपधात्थफान्ताद्वा",
    hindiExplanation = "नकारोपध थकारान्त और फकारान्त धातु से पर सेट् क्त्वा विकल्प से कित् होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 2, optional = true, kramaValue = 120023,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "7.3.86", "6.4.24"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = context.setKtva()?.let { (root, _) -> root.taughtVarnas().let { v -> v.last() in setOf(Vyanjana.THA, Vyanjana.PHA) && v.getOrNull(v.lastIndex - 1) in setOf(Vyanjana.NA, Vyanjana.MA) } && root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }?.endsWith("िँ") != true } == true

    override fun apply(context: DerivationState) = DerivationChange(markKit(context, requireNotNull(context.setKtva()).second, sutra, "").state, "1.2.23: the क्त्वा with इट् stays kit.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.2.23 declined.", applied = false))
}
