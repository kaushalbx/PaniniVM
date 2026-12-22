package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.isAshirling
import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.core.PadaType
import dev.panini.ashtadhyayi.adhyaya6.pada1.isAbhyasta
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.4.112: श्नाभ्यस्तयोरातः. */
object ShnabhyastayorAtahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.112", text = "श्नाभ्यस्तयोरातः",
    hindiExplanation = "कित् या ङित् सार्वधातुक के परे श्ना का आकार लुप्त होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640112,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.PRATYAYA,
    dependencies = setOf("6.4.1", "3.4.113"), stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        // सन् and यङ् are ārdhadhātuka: देदीयते, not *दाद्यते.
        if (context.terms.any { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() }) return false
        // चङ् and लिट् are ārdhadhātuka: 6.4.64 drops the आ there.
        if (context.terms.any { it.upadesha == "चङ्" }) return false
        reduplicated(context)?.let { root ->
            if (listOf("6.4.112", "6.4.113", "6.4.114", "6.4.116", "6.4.117", "6.4.118").any { it in context.appliedSutras }) return false
            if (!isKngitSarvadhatuka(context, root)) return false
            if (root.sourceDhatuId == "02.0068" && context.effectiveContext.rupa.prayoga in setOf(dev.panini.core.Prayoga.KARMANI, dev.panini.core.Prayoga.BHAVE)) return false // दरिद्र्यते
            // देहि, धेहि: 6.4.119 gives ए before हि, not this lopa.
            if (context.effectiveContext.rupa.lakara == Lakara.LOT && "3.4.87" in context.appliedSutras) return false
            // 6.4.113 gives other roots ī before a consonant; a ghu root (दा, धा) is excepted, so it loses ā there too.
            return nextInitial(context, root) is Svara || root.upadesha in setOf("डुदाञ्", "डुधाञ्", "दा", "धा")
        }
        val shna = shna(context) ?: return false
        val lingAtmanepada = context.effectiveContext.rupa.lakara == Lakara.LING &&
            context.effectiveContext.rupa.pada == PadaType.ATMANEPADA
        return isKngitSarvadhatuka(context, shna) &&
            (lingAtmanepada || nextInitial(context, shna) is Svara)
    }

    override fun apply(context: DerivationState): DerivationChange {
        reduplicated(context)?.let { root ->
            return DerivationChange(context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra),
                "6.4.112 elides the ā of a reduplicated base before a k/ṅ-it sārvadhātuka.")
        }
        val shna = requireNotNull(shna(context))
        return DerivationChange(
            context.deleteTermVarnas(shna.id, shna.varnas.lastIndex, 1, sutra),
            "6.4.112 elides the ā of श्ना before a vowel-initial k/ṅ-it sārvadhātuka.",
        )
    }
}

/** A root ending in ā after its abhyāsa: ददा-, दधा-. */
internal fun reduplicated(context: DerivationState) = context.terms.firstOrNull {
    it.kind == TermKind.DHATU && it.id != "abhyasa" && it.varnas.lastOrNull() == Svara.AA
}?.takeIf { context.isAbhyasta() && context.terms.none { it.upadesha == "सन्" || it.upadesha == "यङ्" && it.varnas.isNotEmpty() } } // पिपासतः, देदीयते

internal fun shna(context: DerivationState) = context.terms.firstOrNull {
    it.kind == TermKind.PRATYAYA && it.upadesha == "श्ना" && it.varnas.lastOrNull() == Svara.AA
}

internal fun nextInitial(context: DerivationState, shna: dev.panini.derivation.DerivationTerm): dev.panini.shiksha.Varna? {
    val following = context.terms.drop(context.terms.indexOf(shna) + 1)
    val first = following.firstOrNull { it.varnas.isNotEmpty() } ?: return null
    // 7.1.3/7.1.5 later give झि and झ their vowel-initial substitutes.  The
    // āṅga operation is conditioned by that grammatical substitute, not by
    // the temporary raw spelling of the tiṅ termination.
    return when (first.upadesha) {
        "झि", "झ" -> Svara.A
        else -> first.varnas.first()
    }
}

internal fun isKngitSarvadhatuka(context: DerivationState, shna: dev.panini.derivation.DerivationTerm): Boolean {
    val following = context.terms.drop(context.terms.indexOf(shna) + 1)
    if (following.firstOrNull()?.upadesha == "यक्") return false // यक् is ārdhadhātuka: दरिद्र्यते, not *दरिद्रीयते*
    val ending = following.lastOrNull { it.kind == TermKind.PRATYAYA } ?: return false
    if (context.effectiveContext.rupa.lakara == Lakara.LOT &&
        context.effectiveContext.rupa.purusha == Purusha.UTTAMA &&
        context.allEffectiveTerms.none { "3.4.92" in it.establishedBySutras }
    ) return false
    val sarvadhatuka = context.samjnas.any { it.targetId == ending.id && it.samjna == Samjna.SARVADHATUKA } &&
        // 3.4.115 लिट् च: a लिट् ending is ārdhadhātuka, not sārvadhātuka.
        context.effectiveContext.rupa.lakara != Lakara.LIT &&
        // तास्, स्य, सिच् and the यासुट् of āśīrliṅ stand between: दरिद्रिता, दरिद्र्यात्.
        context.effectiveContext.rupa.lakara !in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG) && !context.effectiveContext.isAshirling
    // The ङ् of महिङ् only closes the pratyāhāra तिङ्: ददामहै.
    val explicitKngit = following.any { it.hasEffectiveMarker(ItMarker.KIT) || it.sourceTingAffix == null && it.hasEffectiveMarker(ItMarker.NGIT) }
    return sarvadhatuka && (explicitKngit || !ending.hasEffectiveMarker(ItMarker.P))
}
