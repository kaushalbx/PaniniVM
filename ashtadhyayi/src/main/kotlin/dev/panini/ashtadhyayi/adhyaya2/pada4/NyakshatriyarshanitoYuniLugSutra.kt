package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.58 ण्यक्षत्रियार्षञितो यूनि लुगणिञोः: after a gotra word in ण्य, of a kṣatriya or a ṛṣi, or in an affix with ञ्, the अण् and इञ् of the युवन् go: कौरव्य, वासिष्ठ, बैद, तैकायनि, father and son alike. */
object NyakshatriyarshanitoYuniLugSutra : TaddhitaLukSutra(
    "2.4.58", "ण्यक्षत्रियार्षञितो यूनि लुगणिञोः",
    "ण्य-प्रत्ययान्त, क्षत्रिय और ऋषि के गोत्र तथा ञित्-प्रत्ययान्त शब्दों से युवन् अर्थ के अण् और इञ् का लुक् होता है।",
    setOf(DerivationalMeaning.YUVAN_APATYA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha in setOf("अण्", "इञ्") &&
        (stem.madeWith("ण्य", "यञ्", "अञ्", "इञ्", "फिञ्", "ञ्य") || stem.madeWith("अण्") && (state.says(DerivationalEnvironment.KSHATRIYA) || state.says(DerivationalEnvironment.RSHI)))
}
