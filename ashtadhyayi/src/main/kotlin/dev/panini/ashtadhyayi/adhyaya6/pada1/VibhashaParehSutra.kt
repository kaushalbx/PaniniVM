package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya7.pada4.nearestUpasarga
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.44 विभाषा परेः: after परि the prohibition is an option: परिवीय, परिव्याय. */
object VibhashaParehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.44", text = "विभाषा परेः",
    hindiExplanation = "परि से परे व्येञ् को ल्यप् में विकल्प से सम्प्रसारण नहीं होता।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610044,
    stage = SutraStage.ANGAKARYA,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.15"),
), DerivationSutra {
    fun governs(context: DerivationState) = nearestUpasarga(context) == "परि"

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && governs(context) && context.terms.any { it.sourceDhatuId == "01.1162" && it.varnas.getOrNull(1) == Vyanjana.YA } && context.terms.any { it.matchesAffix(KrtAffix.LYAP) }

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "6.1.44 keeps samprasāraṇa from व्ये after परि.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.1.44 declined.", applied = false))
}
