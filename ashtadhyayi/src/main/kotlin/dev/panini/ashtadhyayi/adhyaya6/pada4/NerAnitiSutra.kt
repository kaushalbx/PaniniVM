package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.isAshirling
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.core.SanadiAffix
import dev.panini.core.KrtAffix
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.matchesAnyAffix
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.HasDerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.derivation.consumeAffixForDrop
import dev.panini.shiksha.Svara
import dev.panini.shiksha.isDirgha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.4.51 णेरनिटि. Deletes णि in the supported aniṭ ārdhadhātuka environments. */
object NerAnitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.51",
    text = "णेरनिटि",
    hindiExplanation = "अनिट् आर्धधातुक प्रत्यय परे होने पर णि का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640051,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    dependencies = setOf("6.4.1"),
    blocks = setOf("7.3.84"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras || "6.4.57" in context.appliedSutras) return false
        // The इट् of 6.4.62 is asiddha for this rule (Kāśikā on 6.4.62), so णि stands before an aniṭ affix: कारिता, कारिषीष्ट.
        val ni = context.terms.indexOfFirst(::isNi)
        if (ni >= 0 && CinvadSutra.gradingAffix(context.terms, ni)?.let { CinvadSutra.CINVAT in it.establishedBySutras } == true) return true
        if (!(context.terms.any { it.upadesha == "चङ्" } ||
            // 3.4.114: यक् is ārdhadhātuka: योज्यते.
            context.terms.any { it.upadesha == "यक्" || it.upadesha == "चिण्" } ||
            context.effectiveContext.isAshirling ||
            HasDerivationalEnvironment(DerivationalEnvironment.ARDHADHATUKA).matches(context))
        ) return false
        val nicIndex = context.terms.indexOfFirst { isNi(it) }
        if (nicIndex < 0) return false
        if (context.terms.any { it.upadesha == "सिँच्" }) return false // अकारयिषाताम्
        // āśīrliṅ: before the यासुट्, not before a सीयुट् with its इट् (चोर्यात्, चोरयिषीष्ट).
        if (context.effectiveContext.isAshirling) return context.terms.getOrNull(nicIndex + 1)?.let { it.id == "yasut" && !it.itProcessingPending } == true
        // तास् and स्य take इट् after णि (7.2.35), so णि is not before an aniṭ affix: मुद्रयिष्येते.
        if (context.effectiveContext.rupa.lakara in setOf(dev.panini.core.Lakara.LUT, dev.panini.core.Lakara.LRT, dev.panini.core.Lakara.LRNG)) return false
        // 6.4.55 makes णि अय् before आम्, and 3.1.35 brings that आम् to a णिजन्त root in लिट्: योजयाञ्चकार.
        if (AyamantalvayyetnvishnushuSutra.matches(context) ||
            dev.panini.ashtadhyayi.adhyaya3.pada1.KasPratyayadAmAmantreLitSutra.matches(context)) return false
        // 7.4.1 reads the aṅga before णि: it applies first (अचीकरत्).
        if (dev.panini.ashtadhyayi.adhyaya7.pada4.NauCangyUpadhayaHrasvahSutra.matches(context)) return false
        val following = context.terms.drop(nicIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        val vowelInitialAfterItProcessing = following.upadesha == "यक्" || following.upadesha == "चिण्" || following.varnas.firstOrNull() is Svara ||
            following.matchesAnyAffix(KrtAffix.GHAN, KrtAffix.LYUT, KrtAffix.KVIP) ||
            // यत् (भाजि + यत्, भाज्य): 7.2.35 gives इट् only before a वल्-initial affix, and वल् excludes य, so a य-initial affix is aniṭ.
            (following.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.YA && !following.matchesAffix(KrtAffix.LYAP))
        // ल्यप् is consonant-initial but aniṭ. The heavy preceding syllable
        // leaves the light-syllable अय् replacement to 6.4.56.
        val base = context.terms.take(nicIndex).lastOrNull { it.kind == TermKind.DHATU }
        // The अ that 6.4.48 has dropped is still there for this rule (6.4.22): वर्ण + णि is प्रवर्ण्य.
        val baseVarnas = base?.varnas.orEmpty().let { if (it.lastOrNull() == Svara.A) it.dropLast(1) else it }
        val vowelIndex = baseVarnas.indexOfLast { it is Svara }
        // चिञ् of the चुरादि gaṇa is मित् and becomes light by 6.4.92, so its णि is अय् by 6.4.56: प्रचयय्य.
        val heavyLyap = following.matchesAffix(KrtAffix.LYAP) && vowelIndex >= 0 && base?.sourceDhatuId != "10.0124" &&
            ((baseVarnas[vowelIndex] as Svara).isDirgha || baseVarnas.size - vowelIndex - 1 >= 2)
        return (vowelInitialAfterItProcessing || heavyLyap) && context.terms.none { it.id == "it-agama" }
    }

    /** णि is णिच् or, after कम्, णिङ्: काम्यते, अकामि. */
    private fun isNi(term: DerivationTerm) = (term.matchesAffix(SanadiAffix.NIC) || term.upadesha == "णिङ्") && term.varnas == listOf(Svara.I)

    private val avadesha: Map<dev.panini.shiksha.Varna, List<dev.panini.shiksha.Varna>> = mapOf(
        Svara.AI to listOf(Svara.AA, dev.panini.shiksha.Vyanjana.YA), Svara.AU to listOf(Svara.AA, dev.panini.shiksha.Vyanjana.VA))

    override fun apply(context: DerivationState): DerivationChange {
        val nic = context.terms.first(::isNi)
        // 6.1.78 has read the vṛddhi vowel before this णि: भौ + इ is भावि, so भाव्यते, नाय्यते.
        val base = context.terms.getOrNull(context.terms.indexOf(nic) - 1)?.takeIf {
            it.varnas.lastOrNull() in avadesha && context.terms.any { term -> term.upadesha == "यक्" || term.upadesha == "चिण्" || term.matchesAffix(KrtAffix.LYAP) || term.matchesAffix(KrtAffix.YAT) || term.id == "yasut" || CinvadSutra.CINVAT in term.establishedBySutras }
        }
        val ready = if (base == null) context else context.replaceTermVarna(base.id, base.varnas.lastIndex,
            avadesha.getValue(base.varnas.last()), "6.1.78")
        return DerivationChange(
            state = ready.copy(
                terms = ready.terms.filterNot { it.id == nic.id },
                droppedTerms = context.droppedTerms + consumeAffixForDrop(nic, sutra),
                stage = DerivationStage.ANGAKARYA,
            ),
            explanation = "6.4.51 deletes the णि ending before a supported aniṭ ārdhadhātuka suffix.",
        )
    }
}
