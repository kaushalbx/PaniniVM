package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.39 न लिङि: विवरिषीष्ट, प्रावरिषीष्ट, आस्तरिषीष्ट. */
object NaLingiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.39", text = "न लिङि",
    hindiExplanation = "वॄ के बाद के इट् को लिङ् में दीर्घ नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720039,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(lakara: Lakara?) = lakara == Lakara.LING

    /** 7.2.38 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.39 acts through 7.2.38.")
}
