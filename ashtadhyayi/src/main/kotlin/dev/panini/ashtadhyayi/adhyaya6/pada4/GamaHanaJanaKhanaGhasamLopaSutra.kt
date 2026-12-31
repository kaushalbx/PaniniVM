package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.vakya.Karya
import dev.panini.ashtadhyayi.vakya.ParaNimitta
import dev.panini.ashtadhyayi.vakya.Sthana
import dev.panini.ashtadhyayi.vakya.Sthani
import dev.panini.ashtadhyayi.vakya.Vakya
import dev.panini.ashtadhyayi.vakya.VakyaReader
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.ashtadhyayi.vartika.adhyaya3.pada3.IkShtipauDhatuNirdesheVartika
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object GamaHanaJanaKhanaGhasamLopaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.98",
    text = "गमहनजनखनघसां लोपः क्ङित्यनङि",
    hindiExplanation = "गम्, हन्, जन्, खन्, घस् की उपधा का अङ् से भिन्न अजादि कित्-ङित् प्रत्यय परे लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640098,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf("गमॢँ", "हनँ", "जनँ", "जनीँ", "खनुँ", "घसॢँ", "गम्", "हन्", "जन्", "खन्", "घस्")

    /** The Kāśikā: गमादीनाम् उपधाया लोपो भवति अजादौ क्ङिति प्रत्यये अनङि (अचि from 6.4.77, उपधायाः from 6.4.7). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, dhatuUpadeshas = roots, upadha = setOf(Svara.A)),
        para = ParaNimitta(adi = Pratyahara.AC, kngit = true, notAffixes = setOf("अङ्")),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) गमहनजनखनघसाम् उपधायाः (6.4.7) लोपः अचि (6.4.77) क्ङिति अनङि",
    )

    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (sutra in context.appliedSutras || "6.4.100" in context.appliedSutras) return false
        // जनिषे: the Kāśikā on 7.2.78 has the अ stay there.
        if ("7.2.78" in context.appliedSutras) return false
        if (root.upadesha !in roots || root.varnas.size != 3 || root.varnas[1] != Svara.A) return false
        // 1.1.57: णि deleted by 6.4.51 still stands between the root and चङ्: अजीगमत्, not अजग्मत्.
        if (dev.panini.ashtadhyayi.adhyaya1.pada1.AcahParasminPurvavidhauSutra.standsBetween(context, "6.4.51")) return false
        val following = context.followingAffix(root) ?: return false
        if (IkShtipauDhatuNirdesheVartika.isNameIk(following.affix)) return false
        return following.firstVarna is Svara && !following.affix.matchesUpadesha("अङ्") && context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.deleteTermVarnas(root.id, VakyaReader.sthanaIndex(vakya, root), 1, sutra),
            "6.4.98 drops the upadhā अ before an अजादि kit/ṅit affix other than अङ्.")
    }
}
