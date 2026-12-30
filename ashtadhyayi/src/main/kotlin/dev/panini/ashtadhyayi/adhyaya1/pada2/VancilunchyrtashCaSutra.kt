package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.24 वञ्चिलुञ्च्यृतश्च: वचित्वा, वञ्चित्वा; लुचित्वा, लुञ्चित्वा; ऋतित्वा, अर्तित्वा. */
object VancilunchyrtashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.24", text = "वञ्चिलुञ्च्यृतश्च",
    hindiExplanation = "वञ्च्, लुञ्च्, ऋत् से पर सेट् क्त्वा विकल्प से कित् होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 2, optional = true, kramaValue = 120024,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "7.3.86", "6.4.24"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = context.setKtva()?.let { (root, _) -> root.taughtVarnas().toDevanagari() in setOf("वञ्च्", "वन्च्", "लुञ्च्", "लुन्च्", "ऋत्") } == true

    override fun apply(context: DerivationState) = DerivationChange(markKit(context, requireNotNull(context.setKtva()).second, sutra, "").state, "1.2.24: the क्त्वा with इट् stays kit.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.2.24 declined.", applied = false))
}
