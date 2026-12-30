package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.IdVrddhauSutra
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.21 देवताद्वन्द्वे च: आग्निमारुतं कर्म; but स्कान्दविशाखः, ब्राह्मप्रजापत्यम्, which share no hymn or offering. */
object DevataDvandveCaVrddhiSutra : UttarapadaVrddhiSutra(
    "7.3.21", "देवताद्वन्द्वे च",
    "देवताद्वन्द्व में पूर्वपद और उत्तरपद दोनों के आदि अच् को वृद्धि होती है।",
) {
    internal val deities = listOf("मरुत्", "वरुण", "विष्णु", "सोम", "पूषन्", "पर्जन्य", "वायु", "बृहस्पति", "अग्नि", "रुद्र")

    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = if (!state.says(DEVATA_DVANDVA)) null else later(stem, deities)?.takeIf { !NendrasyaParasyaSutra.forbids(stem, it) }?.let { MemberVrddhi(it, true to (IdVrddhauSutra.governs(stem) || !DirghacCaVarunasyaSutra.forbids(stem, it))) }

    /** 6.3.28: with the later member to have vṛddhi, अग्नि has its इ again, and so no long vowel stands before वरुण. */
    override fun prepared(state: DerivationState, stem: DerivationTerm) =
        if (IdVrddhauSutra.governs(stem.varnas)) state.replaceTermVarna(stem.id, 3, listOf(Svara.I), IdVrddhauSutra.sutra) else state
}
