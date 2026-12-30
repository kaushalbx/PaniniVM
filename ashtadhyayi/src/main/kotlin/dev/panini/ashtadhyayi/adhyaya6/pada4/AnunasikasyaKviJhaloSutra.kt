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
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.4.15 अनुनासिकस्य क्विझलोः क्ङिति: a root ending in a nasal lengthens its upadhā before a झलादि kit/ṅit affix:
 * शान्तः, क्रान्तः, दान्तः. The roots of 6.4.37 lose the nasal instead (गतः), so nothing remains for this rule.
 */
object AnunasikasyaKviJhaloSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.15",
    text = "अनुनासिकस्य क्विझलोः क्ङिति",
    hindiExplanation = "अनुनासिकान्त अङ्ग की उपधा को क्वि अथवा झलादि कित्-ङित् प्रत्यय परे दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640015,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra, VakyaSutra {
    private val nasals = setOf(Vyanjana.NA, Vyanjana.MA, Vyanjana.NNA, Vyanjana.NGA, Vyanjana.NYA)
    private val lengthened = mapOf(Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU)

    /** The Kāśikā: अनुनासिकान्तस्याङ्गस्योपधाया दीर्घो भवति क्वौ झलादौ च क्ङिति (उपधायाः 6.4.7, दीर्घः 6.3.111). */
    override val vakya = Vakya(
        sthani = Sthani(Sthana.UPADHA, antya = nasals, upadha = lengthened.keys),
        para = ParaNimitta(adi = Pratyahara.JHAL, kngit = true, kvi = true),
        karya = Karya.DIRGHA,
        anuvrtti = "अङ्गस्य (6.4.1) अनुनासिकान्तस्य उपधायाः (6.4.7) दीर्घः (6.3.111) क्विझलोः क्ङिति",
    )

    override fun matches(context: DerivationState): Boolean {
        if (NaKticiDirghashcaSutra.forbids(context) || "6.4.45" in context.appliedSutras) return false
        if (sutra in context.appliedSutras) return false
        val root = context.verbalRoot() ?: return false
        if (root.varnas.lastOrNull() !in nasals || root.varnas.getOrNull(root.varnas.lastIndex - 1) !in lengthened.keys) return false
        if (AnudattopadeshaAnunasikaLopaSutra.matches(context) || JanaSanaKhanamSanjhaloSutra.matches(context)) return false
        // 6.4.12 इन्हन्पूषार्यम्णां शौ keeps the length of हन् for शि, so क्वि gives none: वृत्रहन्.
        if (context.rootBeforeKvi() != null && root.sourceDhatuId == "02.0002") return false
        // 6.4.18 क्रमश्च क्त्वि makes this optional for क्रम् before a झलादि क्त्वा (that sūtra gives both).
        if (isKramKtva(context)) return false
        // क्वौ: प्रशान्, प्रतान् (शम्, तम् + क्विप्). The roots of 6.4.40 lose the nasal instead.
        if (context.rootBeforeKvi() != null) return !GamahKvauSutra.matches(context)
        val following = context.followingAffix(root) ?: return false
        return isJhal(following.firstVarna) && context.isKngit(following.affix)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.verbalRoot())
        return DerivationChange(context.replaceTermVarna(root.id, VakyaReader.sthanaIndex(vakya, root), VakyaReader.result(vakya, root), sutra),
            "6.4.15 lengthens the upadhā of the nasal-final root before a झलादि kit/ṅit affix.")
    }
}
