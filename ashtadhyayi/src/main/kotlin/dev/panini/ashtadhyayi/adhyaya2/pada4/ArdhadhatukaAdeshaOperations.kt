package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.toVarnas

/** The root's entry in the Dhātupāṭha. */
internal fun DerivationTerm.listedRoot() = sourceDhatuId?.let { DhatuPatha.find(it) }

private val ardhadhatukaLakaras = setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG)

/** 2.4.35 आर्धधातुके: the affix that is meant is ārdhadhātuka, even before it is introduced (विषयसप्तमी). */
internal fun DerivationState.ardhadhatukaVishaya(): Boolean {
    val context = effectiveContext
    if (context.requestedSanadi.isNotEmpty()) return true
    // In the passive यक् (3.1.67) is ārdhadhātuka: भूयते, उच्यते.
    if (context.rupa.lakara != null && context.rupa.prayoga in setOf(dev.panini.core.Prayoga.KARMANI, dev.panini.core.Prayoga.BHAVE)) return true
    // A root that is only named (इक्श्तिपौ धातुनिर्देशे) keeps its own form, as Pāṇini names it: अजेः, not a form of वी.
    if (context.requestedKrt.any { it == "इक्" || it == "श्तिप्" } || samjnas.any { it.samjna == dev.panini.shiksha.Samjna.IK_PRATYAYA }) return false
    val lakara = context.rupa.lakara ?: return context.requestedKrt.isNotEmpty()
    return lakara in ardhadhatukaLakaras || context.isAshirling
}

/** The root whose Dhātupāṭha id is in [ids], not yet doubled. */
internal fun DerivationState.rootForAdesha(vararg ids: String): DerivationTerm? {
    if (allEffectiveTerms.any { it.id == "abhyasa" }) return null
    val root = terms.firstOrNull { it.kind == TermKind.DHATU } ?: return null
    return root.takeIf { it.sourceDhatuId in ids && it.varnas.isNotEmpty() }
}

/** Puts the Dhātupāṭha root [id] in place of [root]. */
internal fun DerivationState.replaceRootWith(root: DerivationTerm, id: String, sutra: String): DerivationState {
    val entry = requireNotNull(DhatuPatha.find(id)) { "No root $id in the Dhātupāṭha." }
    val replaced = replaceTermVarnaRange(root.id, 0, root.varnas.size, entry.derivationalSurface.toVarnas(), emptyMap(), sutra)
    val term = replaced.terms.single { it.id == root.id }
    return replaced.replaceTerm(root.id, term.copy(upadesha = entry.upadesha, itStatus = entry.itStatus,
        sourceDhatuId = entry.id, sourceDhatuKrama = entry.krama))
}

/** Puts a substitute that is no listed root (वय्, दिगि, गा) in place of [root], which it still counts as (1.1.56). */
internal fun DerivationState.replaceRootWithForm(root: DerivationTerm, surface: String, itStatus: ItStatus, sutra: String): DerivationState {
    val replaced = replaceTermVarnaRange(root.id, 0, root.varnas.size, surface.toVarnas(), emptyMap(), sutra)
    val term = replaced.terms.single { it.id == root.id }
    return replaced.replaceTerm(root.id, term.copy(itStatus = itStatus))
}

internal val DerivationState.meansLit get() = effectiveContext.rupa.lakara == Lakara.LIT && effectiveContext.requestedSanadi.isEmpty()
internal val DerivationState.meansLung get() = effectiveContext.rupa.lakara == Lakara.LUNG && effectiveContext.requestedSanadi.isEmpty()
internal val DerivationState.meansSan get() = "सन्" in effectiveContext.requestedSanadi
internal val DerivationState.meansYang get() = "यङ्" in effectiveContext.requestedSanadi
internal val DerivationState.meansNic get() = "णिच्" in effectiveContext.requestedSanadi

/** What [sutra] speaks of stays as it is: the other side of an option, which the sūtras it overrules must respect. */
internal fun DerivationState.retaining(sutra: String): DerivationState =
    copy(terms = terms.mapIndexed { index, term -> if (index == 0) term.copy(establishedBySutras = term.establishedBySutras + "$sutra:na") else term })
