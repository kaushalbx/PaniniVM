package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.ashtadhyayi.adhyaya7.pada3.verbalRoot
import dev.panini.derivation.DerivationTerm
import dev.panini.ashtadhyayi.adhyaya8.pada2.kvibantaRootStart
import dev.panini.ashtadhyayi.adhyaya8.pada2.endsPadaBeforeSup
import dev.panini.ashtadhyayi.adhyaya8.pada2.kvibantaRoot
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.37 एकाचो बशो भष् झषन्तस्य स्ध्वोः: a monosyllabic root beginning with बश् (ब ग ड द) and ending in झष् takes the
 * corresponding भष् (भ घ ढ ध) initially before स् or ध्व, and at the end of the pada (च): धोक्षि, धुग्ध्वे, अधोक्, भोत्स्यति.
 * A final ह counts, being झष् by 8.2.31/8.2.32 in these very contexts.
 */
object EkacoBashoBhashSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.37",
    text = "एकाचो बशो भष् झषन्तस्य स्ध्वोः",
    hindiExplanation = "झषन्त एकाच् धातु के बश् को सकार, ध्व परे अथवा पदान्त में भष् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820037,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val bhash: Map<Varna, Varna> = mapOf(Vyanjana.BA to Vyanjana.BHA, Vyanjana.GA to Vyanjana.GHA,
        Vyanjana.DDA to Vyanjana.DDHA, Vyanjana.DA to Vyanjana.DHA)
    private val jhashFinal: Set<Varna> = setOf(Vyanjana.JHA, Vyanjana.BHA, Vyanjana.GHA, Vyanjana.DDHA, Vyanjana.DHA, Vyanjana.HA)

    /** At a pada's end a क्विबन्त stem's root takes it too: अर्थभुत्, गोधुक्, पर्णघुट् (Kāśikā). */
    private fun kvibanta(context: DerivationState): Pair<DerivationTerm, Int>? {
        val stem = context.kvibantaRoot()?.takeIf { it.varnas.lastOrNull() in jhashFinal && context.endsPadaBeforeSup(it) } ?: return null
        return stem.kvibantaRootStart()?.takeIf { stem.varnas[it] in bhash.keys }?.let { stem to it }
    }

    override fun matches(context: DerivationState): Boolean {
        if (kvibanta(context) != null) return true
        val root = context.verbalRoot() ?: return false
        if (root.varnas.count { it is Svara } != 1 || root.varnas.firstOrNull() !in bhash.keys ||
            root.varnas.lastOrNull() !in jhashFinal) return false
        val rest = context.terms.drop(context.terms.indexOf(root) + 1).flatMap { it.varnas }
        return rest.isEmpty() || rest.first() == Vyanjana.SA || (rest.first() == Vyanjana.DHA && rest.getOrNull(1) == Vyanjana.VA)
    }

    override fun apply(context: DerivationState): DerivationChange {
        kvibanta(context)?.let { (stem, at) -> return DerivationChange(
            context.replaceTermVarna(stem.id, at, listOf(bhash.getValue(stem.varnas[at])), sutra),
            "8.2.37 replaces the बश् of the root ending in झष् with भष् at the pada's end.") }
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, 0, listOf(bhash.getValue(root.varnas.first())), sutra),
            "8.2.37 replaces the initial बश् of the झषन्त monosyllabic root with भष्.")
    }
}
