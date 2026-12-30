package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: the ह् of these four may be घ् before झल् and at the end of a word, or ढ् by 8.2.31: द्रोग्धा, द्रोढा; मुग्धः, मूढः. */
object VaDruhamuhaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.33", text = "वा द्रुहमुहष्णुहष्णिहाम्",
    hindiExplanation = "द्रुह्, मुह्, ष्णुह् और ष्णिह् के हकार को झल् परे और पदान्त में विकल्प से घ् होता है।",
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820033,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun takes(upadesha: String?) = upadesha in setOf("द्रुहँ", "मुहँ", "ष्णुहँ", "ष्णिहँ")

    /** The other option: घ् where 8.2.31 has given ढ्, and ढ् where 8.2.32 has given घ्. */
    fun instead(state: DerivationState, root: DerivationTerm, sound: Vyanjana) = DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(sound), sutra),
        "8.2.33: the final ह् of ${root.surface} becomes ${sound.devanagari} (the other option).")

    /** 8.2.31 and 8.2.32 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "8.2.33 acts through 8.2.31 and 8.2.32.")
}
