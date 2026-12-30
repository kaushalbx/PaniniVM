package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.4.66 घुमास्थागापाजहातिसां हलि: their आ becomes ई before the kit, consonant-initial यक्: दीयते, स्थीयते, पीयते.
 * The same before a consonant-initial kit kṛt affix (क्त, क्तवतुँ, क्त्वा, क्तिन्): पीत, गीत, धीत, हीन. Roots with a
 * specific substitute there are left to it: 7.4.40 (दो, सो, मा, स्था: दित, स्थित), 7.4.42 (डुधाञ्: हित), 7.4.46 (दा: दत्त)
 * and 7.4.43 (हा before क्त्वा: हित्वा). */
object GhumasthaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.66",
    text = "घुमास्थागापाजहातिसां हलि",
    hindiExplanation = "घु, मा, स्था, गा, पा, हा और सा के आकार को हलादि कित्-ङित् आर्धधातुक परे ईकार होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640066,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val yak = context.terms.indexOfFirst { (it.upadesha == "यक्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty()) && !it.itProcessingPending } // दीयते, देदीयते
        context.terms.getOrNull(yak - 1)?.takeIf {
            it.kind == TermKind.DHATU && it.varnas.lastOrNull() == Svara.AA && isGhumasthadi(it, context)
        }?.let { return it }
        // After the गाङ् of 2.4.50 सिच् and स्य are ṅit (1.2.1): अध्यगीष्ट, अध्यगीष्यत.
        context.terms.withIndex().firstOrNull { (i, term) -> i > 0 && dev.panini.ashtadhyayi.adhyaya1.pada2.GangkutadibhyoSutra.isGang(context.terms[i - 1]) &&
            context.terms[i - 1].varnas.last() == Svara.AA &&
            term.upadesha in setOf("सिँच्", "स्य") && !term.itProcessingPending && term.varnas.firstOrNull() is Vyanjana
        }?.let { return context.terms[it.index - 1] }
        val krt = context.terms.indexOfFirst {
            it.kind == TermKind.PRATYAYA && !it.itProcessingPending && it.upadesha in kitKrtAffixes && !NaLyapiSutra.forbids(it) &&
                it.hasEffectiveMarker(ItMarker.KIT) && it.varnas.firstOrNull() is Vyanjana
        }
        val root = context.terms.getOrNull(krt - 1)?.takeIf {
            it.kind == TermKind.DHATU && it.id != "abhyasa" && it.varnas.lastOrNull() == Svara.AA && (isGhumasthadi(it, context) ||
                context.terms[krt].upadesha == "क्वनिँप्" && upadeshaOf(it) in dev.panini.ashtadhyayi.adhyaya1.pada1.GhuSutra.ghuRootUpadeshas)
        } ?: return null
        val upadesha = upadeshaOf(root)
        if (upadesha in ownKitSubstitute && context.terms[krt].upadesha != "क्वनिँप्") return null // सुधीवन्
        if (upadesha == "ओँहाक्" && context.terms[krt].upadesha == "क्त्वा") return null
        return root
    }

    private val kitKrtAffixes = setOf("क्त", "क्तवतुँ", "क्त्वा", "क्तिन्", "क्वनिँप्")

    /** Roots whose specific rule replaces them before a त-initial kit affix (7.4.40, 7.4.42, 7.4.46). */
    private val ownKitSubstitute = setOf("दो", "षो", "मा", "माङ्", "मेङ्", "ष्ठा", "स्थाञँ", "डुधाञ्", "डुदाञ्", "दाण्", "देङ्")

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.II), sutra),
            "6.4.66 replaces the आ of the root with ई before यक्.")
    }
}
