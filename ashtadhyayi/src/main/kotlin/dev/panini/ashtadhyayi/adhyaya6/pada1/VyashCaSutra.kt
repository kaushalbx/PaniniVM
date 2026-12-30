package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.43 व्यश्च: nor has व्ये samprasāraṇa before ल्यप्: प्रव्याय; after परि 6.1.44 makes it an option. */
object VyashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.43", text = "व्यश्च",
    hindiExplanation = "ल्यप् में व्येञ् को सम्प्रसारण नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610043,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(context: DerivationState, root: DerivationTerm) = root.sourceDhatuId == "01.1162" && context.terms.any { it.matchesAffix(KrtAffix.LYAP) } &&
        (!VibhashaParehSutra.governs(context) || "6.1.44" in context.appliedSutras)

    /** 6.1.15 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.43 acts through 6.1.15.")
}
