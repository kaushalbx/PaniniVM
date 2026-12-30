package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.4.23 उपसर्गाद्ध्रस्व ऊहतेः: ऊह् after an upasarga is short before a kit or ṅit affix in य्: समुह्यते, अभ्युह्य. Not after आङ्, whose joined ओ is no अण्: समोह्यते. */
object UpasargaddhrasvaUhatehSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.23", text = "उपसर्गाद्ध्रस्व ऊहतेः",
    hindiExplanation = "उपसर्ग से परे ऊह् को यकारादि कित्, ङित् परे ह्रस्व होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740023,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || nearestUpasarga(context).let { it == null || it == "आङ्" || it == "आ" }) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.0735" && it.varnas.firstOrNull() == Svara.UU } ?: return null
        val next = context.followingAffix(root) ?: return null
        return root.takeIf { !next.affix.itProcessingPending && next.firstVarna == Vyanjana.YA && context.isKngit(next.affix) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { context.replaceTermVarna(it.id, 0, listOf(Svara.U), sutra) }, "7.4.23 shortens ऊह् after an upasarga.")
}
