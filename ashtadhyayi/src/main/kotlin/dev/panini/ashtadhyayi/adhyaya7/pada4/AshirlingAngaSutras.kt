package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * The root before a यकारादि kit affix that is neither kṛt nor sārvadhātuka (7.4.22 यि क्ङिति, 7.4.25
 * अकृत्सार्वधातुकयोः): here the kit यासुट् of āśīrliṅ (3.4.104) and यक् (3.1.67): क्रियते, श्रूयते, स्मर्यते.
 */
private fun rootBeforeKitYasut(context: DerivationState): DerivationTerm? {
    val index = context.terms.indexOfFirst {
        (it.upadesha == "यक्" && !it.itProcessingPending) ||
            (context.effectiveContext.isAshirling && it.id == "yasut" && it.hasEffectiveMarker(ItMarker.KIT))
    }
    if (index <= 0) return null
    return context.terms[index - 1].takeIf { it.kind == TermKind.DHATU && it.id != "abhyasa" }
}

private fun upadeshaOf(root: DerivationTerm) =
    root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha

/** 7.4.29's roots: ऋ (अर्तिः, both ऋ गतौ) and a ऋ-final root that begins with a consonant cluster (स्मृ, ह्वृ). */
private fun takesArtiGuna(root: DerivationTerm): Boolean {
    val v = root.varnas
    if (v.lastOrNull() != Svara.R) return false
    return (v.size == 1 && upadeshaOf(root) == "ऋ") || (v.size >= 3 && v[0] is Vyanjana && v[1] is Vyanjana)
}

/** 7.4.29 गुणोऽर्तिसंयोगाद्योः: अर्यात्, स्मर्यात् (it overrides both 7.4.28 and 1.1.5). */
object GunoArtisamyogadyohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.29", text = "गुणोऽर्तिसंयोगाद्योः",
    hindiExplanation = "ऋ धातु और संयोगादि ऋकारान्त धातु को यकारादि कित् लिङ् परे गुण होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740029,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DHATU, blocks = setOf("7.4.28"),
), DerivationSutra {
    private fun root(context: DerivationState) = rootBeforeKitYasut(context)?.takeIf(::takesArtiGuna)
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.A, Vyanjana.RA), sutra),
            "7.4.29 gives guṇa to the ऋ before the kit liṅ.")
    }
}

/** 7.4.28 रिङ् शयग्लिङ्क्षु (with 7.4.27 अकृत्सार्वधातुकयोः): the final ऋ becomes रि before the kit liṅ: क्रियात्, ह्रियात्. */
object RingShayaglingkshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.28", text = "रिङ् शयग्लिङ्क्षु",
    hindiExplanation = "श, यक् और यकारादि आर्धधातुक लिङ् परे ऋकारान्त अङ्ग को रिङ् आदेश होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740028,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) =
        rootBeforeKitYasut(context)?.takeIf { it.varnas.lastOrNull() == Svara.R && !takesArtiGuna(it) }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.RA, Svara.I), sutra),
            "7.4.28 replaces the final ऋ with रि (रिङ्) before the kit liṅ.")
    }
}

/** 7.4.25 अकृत्सार्वधातुकयोर्दीर्घः: a final इ or उ is lengthened before it: चीयात्, जीयात्, स्तूयात्. */
object AkrtsarvadhatukayorDirghahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.25", text = "अकृत्सार्वधातुकयोर्दीर्घः",
    hindiExplanation = "कृत् और सार्वधातुक से भिन्न यकारादि कित्-ङित् प्रत्यय परे अजन्त अङ्ग को दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740025,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU,
), DerivationSutra {
    private val long: Map<Varna, Varna> = mapOf(Svara.I to Svara.II, Svara.U to Svara.UU)
    // The रि of 7.4.28 (रिङ्, not 7.4.27 रीङ्) stays short: क्रियात्.
    private fun root(context: DerivationState) = rootBeforeKitYasut(context)?.takeIf {
        it.varnas.lastOrNull() in long && RingShayaglingkshuSutra.sutra !in context.appliedSutras
    }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(long.getValue(root.varnas.last())), sutra),
            "7.4.25 lengthens the final vowel of the aṅga before the kit liṅ.")
    }
}
