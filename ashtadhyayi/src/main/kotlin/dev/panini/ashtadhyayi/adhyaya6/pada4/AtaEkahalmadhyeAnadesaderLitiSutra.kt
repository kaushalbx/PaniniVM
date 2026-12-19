package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.120: अत एकहल्मध्येऽनादेशादेर्लिटि. Before a kit लिट् ending or क्वसु, a root of
 * one अ between single consonants, whose first sound the abhyāsa keeps: लेभे, पेचतुः, पेचिवान्. */
object AtaEkahalmadhyeAnadesaderLitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.120", text = "अत एकहल्मध्येऽनादेशादेर्लिटि",
    hindiExplanation = "लिट् में एक हल् से व्यवहित अकारान्त अभ्यास का लोप और धातु के अकार का एकार होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640120,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    /** कु and ह् (7.4.62), and the aspirates (8.4.54). */
    private val changedInAbhyasa = setOf<dev.panini.shiksha.Varna>(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA, Vyanjana.HA,
        Vyanjana.CHA, Vyanjana.JHA, Vyanjana.TTHA, Vyanjana.DDHA, Vyanjana.THA, Vyanjana.DHA, Vyanjana.PHA, Vyanjana.BHA)

    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LIT) return false
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        if (dhatu.varnas.size != 3 || dhatu.varnas[0] !is Vyanjana || dhatu.varnas[1] != Svara.A || dhatu.varnas[2] !is Vyanjana) return false
        // अनादेशादेः: the abhyāsa begins with the root's own sound, which 7.4.62 and 8.4.54 would not change (not चकार, बभण).
        if (abhyasa.varnas != dhatu.varnas.take(2) || dhatu.varnas[0] in changedInAbhyasa) return false
        // 6.4.126 न शसददवादिगुणानाम्: not शस्, दद् or a व-initial root.
        if (dhatu.varnas[0] == Vyanjana.VA || dhatu.upadesha.let { u -> u.startsWith("शस") || u.startsWith("दद") }) return false
        val entry = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) }
        // …गुणानाम्: nor an अ that guṇa made (शॄ: शशरतुः).
        if (entry != null && entry.derivationalSurface.toVarnas().getOrNull(1) != Svara.A) return false
        // जन् loses its upadhā before these endings by 6.4.98: जज्ञे.
        if (entry?.upadesha in setOf("जनीँ", "जनँ")) return false
        if (dhatu.upadesha == "डुलभँष्") return true
        val affix = context.terms.last()
        return "1.2.5" in affix.establishedBySutras || affix.matchesAffix(dev.panini.core.KrtAffix.KVASU) && !affix.itProcessingPending
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        return DerivationChange(
            context.removeTerm("abhyasa", sutra = sutra)
                .replaceTermVarna(dhatu.id, 1, listOf(Svara.E), sutra),
            "6.4.120 deletes the abhyāsa and changes the root vowel अ to ए in the weak perfect stem.",
        )
    }
}
