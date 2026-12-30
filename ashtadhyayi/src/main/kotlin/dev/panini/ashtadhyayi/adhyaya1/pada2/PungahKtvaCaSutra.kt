package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.22 पूङः क्त्वा च: पवितः, पवितवान्, पवित्वा. */
object PungahKtvaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.22", text = "पूङः क्त्वा च",
    hindiExplanation = "पूङ् से पर सेट् निष्ठा और क्त्वा कित् नहीं होते।",
    type = SutraType.NISHEDHA, chapter = 1, pada = 2, optional = false, kramaValue = 120022,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(root: DerivationTerm) = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } == "पूङ्"

    /** the rules that ask for a kit affix asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "1.2.22 acts through the rules that ask for a kit affix.")
}
