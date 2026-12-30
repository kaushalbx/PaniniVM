package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeRawSup
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.101 जराया जरसन्यतरस्याम्: जरसा दन्ताः शीर्यन्ते, जरया; जरसे, जरायै; not before a consonant: जराभ्याम्. */
object JarayaJarasSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.101", text = "जराया जरसन्यतरस्याम्",
    hindiExplanation = "अजादि विभक्ति परे जरा को विकल्प से जरस् आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = true, kramaValue = 720101,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, stage = SutraStage.IT_PROCESSING, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.12", "7.1.13", "7.1.18", "7.1.54", "7.3.105", "7.3.113", "7.3.116", "6.1.101", "6.1.102", "6.1.107", "6.1.103"),
), DerivationSutra {
    override val appliesByDefault = false

    private val consonantal = setOf(null, SupAffix.SU, SupAffix.BHYAM_3, SupAffix.BHIS, SupAffix.BHYAM_4, SupAffix.BHYAS_4, SupAffix.BHYAM_5, SupAffix.BHYAS_5, SupAffix.SUP)

    private fun stem(context: DerivationState) = context.stemBeforeRawSup()?.takeIf { (stem, sup) -> stem.surface == "जरा" && sup.sourceSupAffix !in consonantal }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(stem(context)).let { context.replaceTermVarnaRange(it.id, it.varnas.size - 1, 1, listOf(Svara.A, Vyanjana.SA), emptyMap(), sutra) }, "7.2.101 puts जरस् for जरा.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.2.101 declined.", applied = false))
}
