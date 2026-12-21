package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** 8.2.18 कृपो रो लः: the र् of कृप् becomes ल्, also the one inside its ऋ (Kāśikā): कल्पते, कॢप्त. */
object KrpoRoLahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.18", text = "कृपो रो लः",
    hindiExplanation = "कृप् धातु के र् को ल् होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820018,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private val la = mapOf<Varna, Varna>(Vyanjana.RA to Vyanjana.LA, Svara.R to Svara.L)

    private fun target(context: DerivationState): Pair<DerivationTerm, Int>? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        // कृपेर्धातोः (Kāśikā): कृपूँ सामर्थ्ये and the चुरादि कृपँ अवकल्कने (कल्पयति); not the अदन्त कृप of 10.0408 (कृपयति).
        if (root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "कृपूँ" && root.sourceDhatuId != "10.0278") return null
        val at = root.varnas.indexOfLast { it in la }
        return if (at < 0) null else root to at
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, at) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(root.id, at, listOf(la.getValue(root.varnas[at])), sutra),
            "8.2.18 replaces the र् of कृप् with ल्.")
    }
}
