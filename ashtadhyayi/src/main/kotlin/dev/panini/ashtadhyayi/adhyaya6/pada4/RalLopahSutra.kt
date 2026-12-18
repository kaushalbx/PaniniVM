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
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.4.21 राल्लोपः: after र् the छ् or व् is dropped: मूर्त, तूर्ण, धूर्ण. */
object RalLopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.21",
    text = "राल्लोपः",
    hindiExplanation = "र् से परे छ् और व् का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640021,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    /** The Kāśikā: रेफादुत्तरयोश्छ्वोर्लोपो भवति क्वौ झलादौ च क्ङिति. */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, antya = chhVa, upadha = setOf(Vyanjana.RA)),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true, kvi = true),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) रात् च्छ्वोः (6.4.19) लोपः क्विझलोः क्ङिति (6.4.15)",
    )
    private fun root(context: DerivationState) = context.rootBeforeJhaladiKngit()?.takeIf {
        it.varnas.last() in chhVa && it.varnas.getOrNull(it.varnas.lastIndex - 1) == Vyanjana.RA }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, VakyaReader.sthanaIndex(vakya, root), 1, VakyaReader.result(vakya, root), emptyMap(), sutra),
            "6.4.21 drops the छ्/व् after र्.")
    }
}
