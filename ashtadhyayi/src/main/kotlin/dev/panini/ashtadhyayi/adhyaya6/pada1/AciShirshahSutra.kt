package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.62 अचि शीर्षः: शिरस् is शीर्ष before a taddhita that begins with a vowel: हास्तिशीर्षिः, स्थौलशीर्षम्. */
object AciShirshahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.62", text = "अचि शीर्षः",
    hindiExplanation = "अजादि तद्धित परे शिरस् को शीर्ष होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610062,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val head = "शिरस्".toVarnas()

    /** After the first vowel's vṛddhi (7.2.117), which a stem of शिरस् alone would show in the word itself. */
    private fun stem(context: DerivationState) = context.taddhitaJunction()?.takeIf { it.stem.varnas.size >= head.size && it.stem.varnas.takeLast(head.size) == head && it.affix.varnas.firstOrNull() is Svara }?.stem

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && stem(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(stem(context)).let { context.replaceTermVarnaRange(it.id, it.varnas.size - head.size, head.size, "शीर्ष".toVarnas(), emptyMap(), sutra) }, "6.1.62 puts शीर्ष for शिरस् before a taddhita in a vowel.")
}
