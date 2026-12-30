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

/**
 * 6.4.37 अनुदात्तोपदेशवनतितनोत्यादीनामनुनासिकलोपो झलि क्ङिति: the final nasal of the anudāttopadeśa roots that end
 * in one (the Kāśikā's यम्, रम्, नम्, गम्, हन्, मन्), of वन् (वनति) and of the तनादि roots is lost before a झलादि
 * kit/ṅit affix: हतः, गतः, मतिः.
 */
object AnudattopadeshaAnunasikaLopaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.37",
    text = "अनुदात्तोपदेशवनतितनोत्यादीनामनुनासिकलोपो झलि क्ङिति",
    hindiExplanation = "अनुदात्तोपदेश, वन् तथा तनादि धातुओं के अनुनासिक का झलादि कित्-ङित् प्रत्यय परे लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640037,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val roots = setOf(
        "यमँ", "रमँ", "रमुँ", "णमँ", "गमॢँ", "हनँ", "मनँ",          // anudāttopadeśa, nasal-final
        "वनँ",                                                       // वनति
        "तनुँ", "षणुँ", "क्षणुँ", "क्षिणुँ", "ऋणुँ", "तृणुँ", "घृणुँ", "वनुँ", "मनुँ", // तनोत्यादि
    )
    // A kṛdanta request names the root without its anubandhas; every homonym of these is in the list above.
    private val plainRoots = setOf("यम्", "रम्", "नम्", "गम्", "हन्", "मन्", "वन्", "तन्", "क्षण्", "क्षिण्", "ऋण्", "तृण्", "घृण्")

    /** The Kāśikā: अनुदात्तोपदेशानां वनतेस्तनोत्यादीनां च अनुनासिकलोपो भवति झलादौ किति ङिति प्रत्यये (अङ्गस्य 6.4.1; 1.1.52 places it on the final sound). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.ANTYA, dhatuUpadeshas = roots + plainRoots, antya = setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA)),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true),
        karya = Karya.LOPA,
        anuvrtti = "अङ्गस्य (6.4.1) अनुदात्तोपदेशवनतितनोत्यादीनाम् अनुनासिकस्य लोपः झलि क्ङिति",
    )

    override fun matches(context: DerivationState): Boolean {
        if (NaKticiDirghashcaSutra.forbids(context) || "6.4.45" in context.appliedSutras) return false
        val root = context.verbalRoot() ?: return false
        // हन् before हि is 6.4.36's own occasion (जहि), which 6.4.37 would otherwise always take.
        if (HanterJahSutra.matches(context) || "6.4.36" in context.appliedSutras) return false
        if (sutra in context.appliedSutras || JanaSanaKhanamSanjhaloSutra.matches(context) || "6.4.42" in context.appliedSutras) return false
        if ((root.upadesha !in roots && root.upadesha !in plainRoots) || root.varnas.lastOrNull() !in setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA)) return false
        if (root.sourceDhatuId?.startsWith("10.") == true) return false // the चुरादि तनुँ is not one of the तनोत्यादि: तान्त
        val following = context.followingAffix(root) ?: return false
        return isJhal(following.firstVarna) && context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.deleteTermVarnas(root.id, VakyaReader.sthanaIndex(vakya, root), 1, sutra),
            "6.4.37 drops the root's final nasal before a झलादि kit/ṅit affix.")
    }
}
