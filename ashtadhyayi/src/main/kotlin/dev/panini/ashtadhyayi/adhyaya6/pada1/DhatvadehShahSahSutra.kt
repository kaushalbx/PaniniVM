package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.64 धात्वादेः षः सः: the ष् with which a root is taught is स् when it is said, and the ट्, ठ् or ण् after it is again त्, थ् or न्: सहते, स्था, स्नाति. Not in ष्ठिव् and ष्वष्क् (also read ष्वक्क्). */
object DhatvadehShahSahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.64", text = "धात्वादेः षः सः",
    hindiExplanation = "धातु के आदि षकार को सकार होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 1, optional = false, kramaValue = 610064,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private val dental = mapOf<Varna, Varna>(Vyanjana.TTA to Vyanjana.TA, Vyanjana.TTHA to Vyanjana.THA, Vyanjana.NNA to Vyanjana.NA)

    /** The first sounds of a root taught as [sounds]. */
    fun said(sounds: List<Varna>): List<Varna> = if (sounds.firstOrNull() != Vyanjana.SSA || sounds.getOrNull(1) == Vyanjana.TTHA && sounds.getOrNull(2) == Svara.I && sounds.getOrNull(3) == Vyanjana.VA ||
        sounds.getOrNull(1) == Vyanjana.VA && sounds.getOrNull(3) in setOf<Varna>(Vyanjana.SSA, Vyanjana.KA)) sounds else listOf(Vyanjana.SA) + sounds.drop(1).take(1).map { dental[it] ?: it } + sounds.drop(2)

    /** the Dhātupāṭha, whose entries carry the root as it is said asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.64 acts through the Dhātupāṭha, whose entries carry the root as it is said.")
}
