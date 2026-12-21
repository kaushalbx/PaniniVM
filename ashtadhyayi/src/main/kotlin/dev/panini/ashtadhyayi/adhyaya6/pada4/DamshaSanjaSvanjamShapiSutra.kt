package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.vakya.Karya
import dev.panini.ashtadhyayi.vakya.ParaNimitta
import dev.panini.ashtadhyayi.vakya.Sthana
import dev.panini.ashtadhyayi.vakya.Sthani
import dev.panini.ashtadhyayi.vakya.Vakya
import dev.panini.ashtadhyayi.vakya.VakyaReader
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.98 गमहनजनखनघसां लोपः क्ङित्यनङि: the upadhā अ of गम्, हन्, जन्, खन् and घस् is lost before an अजादि (अचि
 * continues) kit/ṅit affix other than अङ्: जग्मतुः, घ्नन्ति, जज्ञे, चख्नतुः.
 */
object DamshaSanjaSvanjamShapiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.25",
    text = "दंशसञ्जस्वञ्जां शपि",
    hindiExplanation = "दंश्, सञ्ज्, स्वञ्ज् की उपधा के नकार का शप् परे लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640025,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf("दन्शँ", "षञ्जँ", "षन्जँ", "ष्वञ्जँ", "ष्वन्जँ", "दंश्", "सञ्ज्", "स्वञ्ज्")
    private val nasals: Set<Varna> = setOf(Vyanjana.NA, Vyanjana.NYA, Ayogavaha.ANUSVARA)

    /** The Kāśikā: दंश सञ्ज स्वञ्ज इत्येतेषाम् अङ्गानाम् उपधाया नकारस्य लोपो भवति शपि परतः (न and लोपः from 6.4.23–24). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, dhatuUpadeshas = roots, upadha = nasals),
        para = ParaNimitta(orAffixes = setOf("शप्")),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) न (6.4.23) उपधायाः लोपः (6.4.24) दंशसञ्जस्वञ्जां शपि",
    )

    override fun matches(context: DerivationState): Boolean {
        val root = context.verbalRoot() ?: return false
        if (root.varnas.size < 3 || root.varnas[root.varnas.lastIndex - 1] !in nasals) return false
        val upadesha = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in roots && root.upadesha !in roots) return false
        val next = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return false
        return next.matchesUpadesha("शप्") && next.varnas.isNotEmpty()
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.deleteTermVarnas(root.id, VakyaReader.sthanaIndex(vakya, root), 1, sutra),
            "6.4.25 drops the upadhā nasal of दंश्, सञ्ज्, स्वञ्ज् before शप्.")
    }
}
