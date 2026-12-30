package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.25 तृषिमृषिकृशेः काश्यपस्य: तृषित्वा, तर्षित्वा; मृषित्वा, मर्षित्वा; कृशित्वा, कर्शित्वा. */
object TrshimrshikrshehKashyapasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.25", text = "तृषिमृषिकृशेः काश्यपस्य",
    hindiExplanation = "काश्यप के मत में तृष्, मृष्, कृश् से पर सेट् क्त्वा विकल्प से कित् होता है।",
    type = SutraType.VIBHASHA, chapter = 1, pada = 2, optional = true, kramaValue = 120025,
    role = SutraRole.Vidhi, action = SutraAction.ATIDESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "7.3.86", "6.4.24"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = context.setKtva()?.let { (root, _) -> root.taughtVarnas().toDevanagari() in setOf("तृष्", "मृष्", "कृश्") } == true

    override fun apply(context: DerivationState) = DerivationChange(markKit(context, requireNotNull(context.setKtva()).second, sutra, "").state, "1.2.25: the क्त्वा with इट् stays kit.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "1.2.25 declined.", applied = false))
}
