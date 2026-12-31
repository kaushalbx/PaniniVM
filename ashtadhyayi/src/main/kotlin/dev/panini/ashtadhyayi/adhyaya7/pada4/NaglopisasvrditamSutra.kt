package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya3.pada1.hasAyaStem
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.2 नाग्लोपिशास्वृदिताम्: no shortening by 7.4.1 for a stem that has lost an अक्, for शास् and for a root with ऋ as its marker: अममालत्, अशशासत्, अबबाधत्. */
object NaglopisasvrditamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.2", text = "नाग्लोपिशास्वृदिताम्",
    hindiExplanation = "जिस अङ्ग के अक् का लोप हुआ हो, शास् और ऋदित् धातु की उपधा को चङ्परक णि में ह्रस्व नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 4, optional = false, kramaValue = 740002,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    /** अग्लोपिन्: 6.4.48 has dropped the अ of the stem, or णि has taken its ṭi. */
    fun lostAk(context: DerivationState) = "6.4.48" in context.appliedSutras || "6.4.155" in context.appliedSutras || context.hasAyaStem()

    fun bars(root: DerivationTerm): Boolean = rootUpadeshaOf(root).let { it.endsWith("ृँ") || it == "शासुँ" || it == "पेबृ" }

    /** 7.4.1 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.4.2 acts through 7.4.1.")
}
