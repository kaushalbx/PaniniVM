package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** The root before the kit यासुट् of āśīrliṅ (3.4.104), ending in आ. */
private fun aFinalRootBeforeKitLing(context: DerivationState): DerivationTerm? {
    if (!context.effectiveContext.isAshirling) return null
    if (context.terms.none { it.id == "yasut" && it.hasEffectiveMarker(ItMarker.KIT) }) return null
    val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    return root.takeIf { it.varnas.lastOrNull() == Svara.AA }
}

private fun upadeshaOf(root: DerivationTerm) =
    root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha

private fun toE(context: DerivationState, root: DerivationTerm, sutra: String, why: String) = DerivationChange(
    context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.E), sutra), why)

// पा is the bhvādi पा पाने (01.1074), not the adādi पा रक्षणे; गै and सो are आ-final by 6.1.45. धेट् is घु (1.1.20).
private val ghumasthadi = setOf("मा", "माङ्", "मेङ्", "ष्ठा", "स्थाञँ", "गै", "गाङ्", "ओँहाक्", "षो", "धेट्")

/** The roots of 6.4.66 घुमास्थागापाजहातिसाम्. */
private fun isGhumasthadi(root: DerivationTerm, context: DerivationState) =
    SamjnaAssignment(root.id, Samjna.GHU) in context.samjnas || upadeshaOf(root) in ghumasthadi || root.sourceDhatuId == "01.1074"

/** 6.4.66 घुमास्थागापाजहातिसां हलि: their आ becomes ई before the kit, consonant-initial यक्: दीयते, स्थीयते, पीयते.
 * The same before a consonant-initial kit kṛt affix (क्त, क्तवतुँ, क्त्वा, क्तिन्): पीत, गीत, धीत, हीन. Roots with a
 * specific substitute there are left to it: 7.4.40 (दो, सो, मा, स्था: दित, स्थित), 7.4.42 (डुधाञ्: हित), 7.4.46 (दा: दत्त)
 * and 7.4.43 (हा before क्त्वा: हित्वा). */
object GhumasthaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.66", text = "घुमास्थागापाजहातिसां हलि",
    hindiExplanation = "घु, मा, स्था, गा, पा, हा और सा के आकार को हलादि कित्-ङित् आर्धधातुक परे ईकार होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640066,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val yak = context.terms.indexOfFirst { it.upadesha == "यक्" && !it.itProcessingPending }
        context.terms.getOrNull(yak - 1)?.takeIf {
            it.kind == TermKind.DHATU && it.varnas.lastOrNull() == Svara.AA && isGhumasthadi(it, context)
        }?.let { return it }
        val krt = context.terms.indexOfFirst {
            it.kind == TermKind.PRATYAYA && !it.itProcessingPending && it.upadesha in kitKrtAffixes &&
                it.hasEffectiveMarker(ItMarker.KIT) && it.varnas.firstOrNull() is Vyanjana
        }
        val root = context.terms.getOrNull(krt - 1)?.takeIf {
            it.kind == TermKind.DHATU && it.id != "abhyasa" && it.varnas.lastOrNull() == Svara.AA && isGhumasthadi(it, context)
        } ?: return null
        val upadesha = upadeshaOf(root)
        if (upadesha in ownKitSubstitute) return null
        if (upadesha == "ओँहाक्" && context.terms[krt].upadesha == "क्त्वा") return null
        return root
    }

    private val kitKrtAffixes = setOf("क्त", "क्तवतुँ", "क्त्वा", "क्तिन्")

    /** Roots whose specific rule replaces them before a त-initial kit affix (7.4.40, 7.4.42, 7.4.46). */
    private val ownKitSubstitute = setOf("दो", "षो", "मा", "माङ्", "मेङ्", "ष्ठा", "स्थाञँ", "डुधाञ्", "डुदाञ्", "दाण्", "देङ्")

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.II), sutra),
            "6.4.66 replaces the आ of the root with ई before यक्.")
    }
}

/**
 * 6.4.67 एर्लिङि (with 6.4.66 घुमास्थागापाजहातिसां): before a kit liṅ (āśīrliṅ) the घु roots, मा, स्था, गा, पा
 * (to drink), हा (ओहाक्) and सो take ए for their आ: देयात्, धेयात्, स्थेयात्, गेयात्, पेयात्, हेयात्, सेयात्.
 */
object ErLingiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.67", text = "एर्लिङि",
    hindiExplanation = "घु, मा, स्था, गा, पा, हा और सा के आकार को कित् लिङ् परे एकार होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640067,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {

    private fun root(context: DerivationState): DerivationTerm? = aFinalRootBeforeKitLing(context)?.takeIf { isGhumasthadi(it, context) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = toE(context, requireNotNull(root(context)), sutra,
        "6.4.67 replaces the आ of the root with ए before the kit liṅ.")
}

/**
 * 6.4.68 वान्यस्य संयोगादेः: another आ-final root beginning with a consonant cluster takes ए optionally: ग्लेयात् /
 * ग्लायात्, म्लेयात् / म्लायात्.
 */
object VanyasyaSamyogadehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.68", text = "वान्यस्य संयोगादेः",
    hindiExplanation = "अन्य संयोगादि आकारान्त धातु के आकार को कित् लिङ् परे विकल्प से एकार होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640068,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (ErLingiSutra.matches(context) || sutra in context.appliedSutras) return null
        return aFinalRootBeforeKitLing(context)?.takeIf { it.varnas.size >= 3 && it.varnas[0] is Vyanjana && it.varnas[1] is Vyanjana }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) = toE(context, requireNotNull(root(context)), sutra,
        "6.4.68 optionally replaces the आ of a saṃyogādi root with ए before the kit liṅ.")
}
