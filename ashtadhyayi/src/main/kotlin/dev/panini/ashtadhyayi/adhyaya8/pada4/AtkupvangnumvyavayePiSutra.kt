package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.DhatuGana
import dev.panini.core.TingAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.matchesAnyAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.settledTogether
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.HasMorphosyntax
import dev.panini.derivation.TermKind
import dev.panini.derivation.hasCompletedPadaBoundaryBetweenTerms
import dev.panini.derivation.areInSameCompletedPada
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.4.2: aṭ-kup-vāṅ-num-vyavāye'pi.
 * Retroflexion of 'n' to 'ṇ' happens even if sounds of Aṭ, Ku (ka-varga),
 * Pu (pa-varga), Āṅ, or Num intervene between the trigger (r/ṣ) and the target.
 */
object AtkupvangnumvyavayePiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.2",
    text = "अट्कुप्वाङ्नुम्व्यवायेऽपि",
    hindiExplanation = "र् या ष् के बाद न् का ण् होता है, यदि बीच में अट्, क-वर्ग, प-वर्ग, आङ् या नुम् का व्यवधान हो।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840002,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.SANDHI,
    dependencies = setOf("8.4.1")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        eligible(context) && !krtAfterUpasarga(context) && !isRootNasalAfterUpasarga(context)

    /**
     * An upasarga is a pada of its own: its र्/ष् reaches a root's own न only by 8.4.14 (णोपदेश roots),
     * never by 8.4.2 (प्रनन्दनम्, not *प्रणन्दनम्).
     */
    private fun isRootNasalAfterUpasarga(context: DerivationState): Boolean {
        val target = findTarget(context) ?: return false
        val trigger = phonologicalPositions(context)[target.triggerPosition].term
        if (context.samjnas.none { it.targetId == trigger.id && it.samjna == dev.panini.shiksha.Samjna.UPASARGA }) return false
        if (target.term.kind != TermKind.DHATU) return false
        val root = target.term.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) } ?: return false
        return target.varnaIndex < root.derivationalSurface.toVarnas().size
    }

    /**
     * A kṛt न after an upasarga's र्/ष् that 8.4.30 (after णि) or 8.4.31 (a consonant-initial root with
     * an इच् penultimate) makes optional; those sūtras then offer the ṇatva.
     */
    internal fun krtVibhasha(context: DerivationState): String? = krtSutra(context)?.takeIf { it == "8.4.30" || it == "8.4.31" }

    /** The root's sounds as the Dhātupāṭha gives them, when the target न is a kṛt affix's after an upasarga's र्/ष्. */
    private fun krtRoot(context: DerivationState): List<Varna>? {
        val target = findTarget(context) ?: return null
        val trigger = phonologicalPositions(context)[target.triggerPosition].term
        if (context.samjnas.none { it.targetId == trigger.id && it.samjna == dev.panini.shiksha.Samjna.UPASARGA }) return null
        val dhatu = context.allEffectiveTerms.firstOrNull { it.kind == TermKind.DHATU } ?: return null
        val root = dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it) } ?: return null
        val rootVarnas = root.derivationalSurface.toVarnas()
        val inAffix = target.term.kind == TermKind.PRATYAYA ||
            (target.term.id == dhatu.id && target.varnaIndex >= rootVarnas.size)
        return rootVarnas.takeIf { inAffix }
    }

    /** The न is a kṛt affix's after an upasarga's र्/ष्: 8.4.29–8.4.32 decide it, not 8.4.2. */
    internal fun krtAfterUpasarga(context: DerivationState): Boolean = krtRoot(context) != null

    /**
     * Which of 8.4.29–8.4.32 gives ṇatva to a kṛt न after an upasarga: 8.4.30 after णि, 8.4.31 after a
     * consonant-initial root with an इच् penultimate (both optional), 8.4.32 after an इजादि root with नुम् ending in
     * a consonant, and 8.4.29 कृत्यचः when the न follows a vowel. None when the न follows another consonant.
     */
    internal fun krtSutra(context: DerivationState): String? {
        val rootVarnas = krtRoot(context) ?: return null
        val dhatu = context.allEffectiveTerms.first { it.kind == TermKind.DHATU }
        if (context.samjnas.any { it.targetId == dhatu.id && it.samjna == dev.panini.shiksha.Samjna.NIC } ||
            context.allEffectiveTerms.any { it.upadesha == "णिच्" }) return "8.4.30"
        val engine = Ashtadhyayi.pratyaharaEngine
        if (rootVarnas.size >= 3 && rootVarnas.first() is Vyanjana && rootVarnas.last() is Vyanjana &&
            engine.contains(Pratyahara.IC, rootVarnas[rootVarnas.lastIndex - 1])) return "8.4.31"
        if (rootVarnas.size >= 3 && engine.contains(Pratyahara.IC, rootVarnas.first()) && rootVarnas.last() is Vyanjana &&
            rootVarnas[rootVarnas.lastIndex - 1].let { it == Ayogavaha.ANUSVARA || it in nasalStops }) return "8.4.32"
        // 8.4.32 limits 8.4.29: of roots with नुम् that end in a consonant only those that begin with इच् (Kāśikā: प्रमङ्गनम्, परिमङ्गनम्).
        if (rootVarnas.size >= 3 && rootVarnas.last() is Vyanjana &&
            rootVarnas[rootVarnas.lastIndex - 1].let { it == Ayogavaha.ANUSVARA || it in nasalStops }) return null
        val target = requireNotNull(findTarget(context))
        val before = phonologicalPositions(context).getOrNull(target.targetPosition - 1)?.varna
        return if (before != null && engine.contains(Pratyahara.AC, before)) "8.4.29" else null
    }

    private val nasalStops = setOf(Vyanjana.NGA, Vyanjana.NYA, Vyanjana.NNA, Vyanjana.NA, Vyanjana.MA)

    internal fun retroflex(context: DerivationState, by: String): DerivationChange {
        val target = requireNotNull(findTarget(context))
        return DerivationChange(context.replaceTermVarna(target.term.id, target.varnaIndex, listOf(Vyanjana.NNA), by)
            .copy(stage = DerivationStage.FINAL), "$by: optional ṇatva of a kṛt न after an upasarga.")
    }

    internal fun eligible(context: DerivationState): Boolean {
        val target = findTarget(context) ?: return false
        val positions = phonologicalPositions(context)

        if (forbiddenBy(context) != null) return false
        // 8.4.22 हन्तेरत्पूर्वस्य: the न् of हन् becomes ण् only after अ, so वृत्रघ्नः keeps it.
        if (target.term.sourceDhatuId == "02.0002" && target.term.kind == TermKind.PRATIPADIKA && target.varnaIndex > 0 &&
            target.term.varnas[target.varnaIndex - 1] == Vyanjana.GHA) return false
        return positions.subList(target.triggerPosition + 1, target.targetPosition).all { isAllowed(it.varna) }
    }

    /** Only अट्, कु, पु, आङ् and नुम् stand between the र्/ष् and the target न (8.4.2). */
    internal fun reachable(context: DerivationState): Boolean {
        val target = findTarget(context) ?: return false
        return phonologicalPositions(context).subList(target.triggerPosition + 1, target.targetPosition).all { isAllowed(it.varna) }
    }

    /**
     * The sūtra that forbids ṇatva of the target न, if one does: 8.4.34, 8.4.35, 8.4.37, 8.4.39 (each records it
     * through its own object), or "tin" for a tiṅ ending's न, which no trigger reaches.
     */
    internal fun forbiddenBy(context: DerivationState): String? {
        val target = findTarget(context) ?: return null
        val positions = phonologicalPositions(context)

        // रषाभ्यां नो णः समानपदे acts while the pada is made; one that comes finished to a joining keeps its न्: प्राप्नोति, पूर्वनिपाते.
        val trigger = positions[target.triggerPosition]
        if (trigger.term.id == target.term.id && context.settledTogether(target.term, trigger.varnaIndex, target.varnaIndex)) return "own"
        // त्रैयन्यिक: the य् that ends the first pada of त्र्यन्य parts it from the second.
        if (context.effectiveContext.has(dev.panini.derivation.DerivationalEnvironment.PADANTA_YAN) && trigger.term.id == target.term.id) return "own"

        // A stem supplied whole has its own ṇatva settled: the न of अनुलेपनी stays after गात्र-, that of क्षिप्नु after ष्, that of स्रुघ्न in स्रौघ्न.
        // The final न् is open to it before a vowel ending: कर्मणा, मन्त्रिणः.
        val inflected = context.effectiveContext.rupa.vibhakti != null || context.samjnas.any { it.samjna == dev.panini.shiksha.Samjna.TADDHITA || it.samjna == dev.panini.shiksha.Samjna.STRI_PRATYAYA }
        // In a compound the first member's र् does not reach inside the second (8.4.3 allows it in a name): इन्द्राग्नी, दुर्मनसः.
        if (inflected && (context.effectiveContext.samasaType == null || target.term.compoundHeadUpadesha?.toVarnas()?.dropLast(1)?.contains(Vyanjana.NA) == true) &&
            target.term.kind == TermKind.PRATIPADIKA && target.term.sourceDhatuId == null && target.varnaIndex != target.term.upadesha?.toVarnas()?.lastIndex &&
            target.term.upadesha?.toVarnas()?.getOrNull(target.varnaIndex) == Vyanjana.NA) return "own"

        // 8.4.37: padāntasya blocks retroflexion at the end of a word (ending in 'न्')
        if (target.targetPosition == positions.lastIndex ||
            (target.term.formedPadaRupa != null && context.isPadaFinalVarna(target.term, target.varnaIndex))) return "8.4.37"

        // 8.4.39: kṣubhnādiṣu ca blocks ṇatva for kṣubhnādi gaṇa words (e.g. bhuvana, kṣubdha)
        val allVarnas = positions.map { it.varna }
        if (allVarnas.containsSubsequence(bhuvana) || allVarnas.containsSubsequence(kshubdha)) return "8.4.39"
        // क्षुभ्नाति is the gaṇa's head, and the gaṇa is an ākṛtigaṇa (Kāśikā); under 8.3.77 the Kāśikā cites
        // विष्कभ्नाति with the श्ना's न kept. So the न right after the भ् of क्षुभ्/स्कभ् stays.
        if (allVarnas.getOrNull(target.targetPosition - 1) == Vyanjana.BHA &&
            context.allEffectiveTerms.any { term -> (term.sourceDhatuId?.let { id ->
                dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } ?: term.upadesha) in kshubhnadiRoots }) return "8.4.39"
        // क्षुभान keeps its न too.
        if (context.allEffectiveTerms.any { it.sourceDhatuId == "09.0055" } && context.effectiveContext.requestedSanadi.isEmpty() && context.effectiveContext.requestedKrt.isEmpty()) return "8.4.39"
        // आचार्यानी, by the vārttika आचार्यादणत्वं च on 4.1.49.
        if (dev.panini.ashtadhyayi.vartika.adhyaya5.pada1.AcaryadAnatvamCaVartika.names(context)) return "8.4.39"
        if (context.terms.any { it.upadesha == "आचार्य" } && "4.1.49" in context.appliedSutras) return "8.4.39"
        // क्षिप्नु is said with न (Kāśikā on 3.2.140).
        if (context.terms.any { it.id == "krt" && it.upadesha == "क्नु" }) return "8.4.39"
        // तृप्नु is in the gaṇa: तृप्नोति.
        if (context.allEffectiveTerms.any { it.sourceDhatuId == "05.0028" } && context.effectiveContext.requestedKrt.all { it == "श्नु" || it in dev.panini.ashtadhyayi.shitKrt } && context.effectiveContext.requestedSanadi.isEmpty()) return "8.4.39"
        // नृतिर्यङि प्रयोजयति (Kāśikā on 8.4.39): नरीनृत्यते, नर्नर्त्ति.
        if (nrtiYangi(context)) return "8.4.39"

        // 8.4.34 न भाभूपूकमिगमिप्यायीवेपाम्: after an upasarga, the न of a kṛt affix of these roots stays
        // (प्रभानम्, प्रभवनम्, प्रपवनम्, प्रकमनम्, प्रगमनम्, प्रप्यायनम्, प्रवेपनम्).
        // None of these roots has a न of its own, so any न reached is the affix's, even after the affix merges into the root term.
        if (context.terms.any { term ->
                context.samjnas.any { it.targetId == term.id && it.samjna == dev.panini.shiksha.Samjna.UPASARGA } } &&
            context.allEffectiveTerms.any { it.kind == TermKind.DHATU && (it.upadesha in naBhaBhuRoots ||
                it.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } in naBhaBhuRoots) }) return "8.4.34"

        // A न before a dental became anusvāra by 8.3.24 नश्चापदान्तस्य झलि before 8.4.2 could reach it.
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.gana == DhatuGana.RUDHADI }
        val isStrongRudhadiShnam = target.term.id == dhatu?.id &&
            target.term.varnas.getOrNull(target.varnaIndex + 1) is Svara &&
            context.droppedTerms.any { it.upadesha == "श्नम्" }
        val isKryadiShnaNasal = context.terms.any { it.id == "shna" && Vyanjana.NA in it.varnas }

        // Guard: do not retroflex a nasal that lives inside a tiṅ affix term that is not
        // part of a known vikaraṇa nasal (Rudhādi श्नम् infix or Kryādi श्ना).
        // The आनि of लोट् is the one tiṅ ending that 8.4.2 does reach (चोरयाणि).
        // Vibhakti endings (रामाणाम्, ऋषिणा) are also PRATYAYA but are NOT tiṅ affixes,
        // so we specifically exclude only the tiṅ-affix family by upadeśa membership.
        if (!isStrongRudhadiShnam && !isKryadiShnaNasal) {
            val tingUpadeshas = TingAffix.entries.mapTo(mutableSetOf()) { it.upadesha }
            if (target.term.kind == TermKind.PRATYAYA && target.term.upadesha in tingUpadeshas && !isLotAni(context, target.term)) return "tin"
        }

        positions.getOrNull(target.targetPosition + 1)?.varna?.let { next ->
            if (!isStrongRudhadiShnam && !isKryadiShnaNasal && next in dentalVarga) return "8.3.24"
        }

        return null
    }

    /** The आनि of लोट् (3.4.89) is in one pada with its root: चराणि, करवाणि, पुष्याणि. */
    private fun isLotAni(context: DerivationState, term: dev.panini.derivation.DerivationTerm) =
        context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LOT && context.effectiveContext.rupa.purusha == dev.panini.core.Purusha.UTTAMA &&
            context.effectiveContext.rupa.vacana == dev.panini.core.Vacana.EKAVACANA && term.kind == TermKind.PRATYAYA

    /** नृत् with यङ्, which क्षुभ्नादि lists; 8.4.1 reads it too, for the रुक् of नर्नर्त्ति. */
    internal fun nrtiYangi(context: DerivationState) = context.allEffectiveTerms.any { it.upadesha == "यङ्" } &&
        context.terms.any { term -> term.id != "abhyasa" &&
            term.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } == "नृतीँ" }

    /** The न 8.4.2 ff. would reach: its term and index. */
    internal fun targetNasal(context: DerivationState): Pair<dev.panini.derivation.DerivationTerm, Int>? =
        findTarget(context)?.let { it.term to it.varnaIndex }

    override fun apply(context: DerivationState): DerivationChange {
        val target = findTarget(context) ?: return DerivationChange(context, "8.4.2: Target 'n' not found in terms.")

        return DerivationChange(
            state = context.replaceTermVarna(target.term.id, target.varnaIndex, listOf(Vyanjana.NNA), sutra)
                .copy(stage = DerivationStage.FINAL),
            explanation = "8.4.2: Retroflexed 'n' to 'ṇ' with allowed intervenors."
        )
    }

    private fun isAllowed(varna: Varna): Boolean {
        val engine = Ashtadhyayi.pratyaharaEngine
        return engine.contains(Pratyahara.AC, varna) ||
            varna in atRemainder || varna in ku || varna in pu || varna == Ayogavaha.ANUSVARA
    }

    private fun findTarget(context: DerivationState): Target? {
        val positions = phonologicalPositions(context)
        val shna = context.terms.firstOrNull { it.id == "shna" }
        if (shna != null) {
            if (Vyanjana.NNA in shna.varnas) return null
            val targetPosition = positions.indexOfFirst { it.term.id == shna.id && it.varna == Vyanjana.NA }
            if (targetPosition < 0) return null
            val triggerPosition = (targetPosition - 1 downTo 0).firstOrNull { positions[it].varna in triggers } ?: return null
            val owned = positions[targetPosition]
            if (!context.areInSameCompletedPada(positions[triggerPosition].term, positions[triggerPosition].varnaIndex,
                    owned.term, owned.varnaIndex)) return null
            return Target(owned.term, owned.varnaIndex, triggerPosition, targetPosition)
        }
        // The न् right after the ऊर् of ऊर्णु, whatever र् the ending has: ऊर्णोनूयेरन्.
        val urnu = (1..positions.lastIndex).firstOrNull { positions[it].varna == Vyanjana.NA && positions[it - 1].varna == Vyanjana.RA &&
            positions[it - 1].term.id == "ajadi" && positions[it].term.id == "abhyasa" }
        if (urnu != null) return Target(positions[urnu].term, positions[urnu].varnaIndex, urnu - 1, urnu)
        // The न of a vikaraṇa is read from the र्/ष्/ऋ before it, not from one in the ending: वृण्वीरन्.
        val shnu = positions.indexOfFirst { it.term.matchesUpadesha("श्नु") && it.varna == Vyanjana.NA }
        // A root's own न् before व् (रिन्व्, रन्व्) is read inside the root, whatever the affix has: रिण्विता.
        val own = positions.indexOfFirst { it.term.kind == TermKind.DHATU && it.varna == Vyanjana.NA &&
            // so is the नुक् of प्रीञ् (7.3.37): प्रीणयिषीष्ट.
            (it.term.varnas.getOrNull(it.varnaIndex + 1) == Vyanjana.VA || it.term.sourceDhatuId in setOf("09.0002", "10.0373") && it.varnaIndex == it.term.varnas.lastIndex) }
        val inRoot = (own - 1 downTo 0).firstOrNull { positions[it].term.id == positions[own].term.id && positions[it].varna in triggers }
        // So is the न of श्नम् before its अ, whatever the ending has: रिणक्षि.
        val infix = positions.indexOfFirst { it.term.kind == TermKind.DHATU && it.term.gana == DhatuGana.RUDHADI && it.varna == Vyanjana.NA && it.term.varnas.getOrNull(it.varnaIndex + 1) == Svara.A }
        val inInfix = (infix - 1 downTo 0).firstOrNull { positions[it].term.id == positions[infix].term.id && positions[it].varna in triggers }
        if (inInfix != null) return Target(positions[infix].term, positions[infix].varnaIndex, inInfix, infix)
        if (inRoot != null) return Target(positions[own].term, positions[own].varnaIndex, inRoot, own)
        val triggerPosition = if (shnu > 0 && positions.take(shnu).any { it.varna in triggers }) positions.take(shnu).indexOfLast { it.varna in triggers }
            else positions.indexOfLast { it.varna in triggers }
        if (triggerPosition < 0) return null
        val targetPosition = (triggerPosition + 1..positions.lastIndex).firstOrNull { positions[it].varna == Vyanjana.NA } ?: return null
        val triggerOwned = positions[triggerPosition]
        val targetOwned = positions[targetPosition]
        if (!context.areInSameCompletedPada(triggerOwned.term, triggerOwned.varnaIndex, targetOwned.term, targetOwned.varnaIndex)) return null
        if (acrossNumerals(triggerOwned.term, targetOwned.term)) return null

        // Guard: if the r/ṣ trigger is inside a DHATU term but the target न is in a
        // *different* (non-DHATU / suffix) term, the dhātu's internal r/ṣ cannot serve
        // as a cross-term Ṇatva trigger.  This prevents spurious matching in Curādi
        // forms like चोर-य-आनि where र is buried in the stem and न is a suffix sound.
        // Note: when both trigger and target are in the same DHATU (e.g. Rudhadi's
        // शनम्-infixed forms like रुनध्), the rule should still fire.
        if (triggerOwned.term.id != targetOwned.term.id) {
            val isKrdantaNimitta = context.samjnas.any {
                it.targetId == triggerOwned.term.id &&
                    it.samjna in setOf(dev.panini.shiksha.Samjna.ANIYAR, dev.panini.shiksha.Samjna.LYUT)
            } ||
                // The niṣṭhā न of 8.2.42 ff. (द्राण, वृक्ण) is in the same pada as its root.
                targetOwned.term.id == "krt" ||
                // 6.1.77 has joined the आन of शानच् to the उ of the eighth class: कुर्वाण.
                targetOwned.term.id == "tanadi-u" && "शानच्" in context.effectiveContext.requestedKrt ||
                // and so is कानच्: सुषुवाण, चक्राण.
                targetOwned.term.id == "kanac_pratyaya" ||
                targetOwned.term.matchesAnyAffix(dev.panini.core.KrtAffix.KTA, dev.panini.core.KrtAffix.KTAVATU, dev.panini.core.KrtAffix.KTIN)
            if (triggerOwned.term.kind == TermKind.DHATU && !isKrdantaNimitta && shnu < 0 && !isLotAni(context, targetOwned.term)) return null
        }
        return Target(targetOwned.term, targetOwned.varnaIndex, triggerPosition, targetPosition)
    }

    /**
     * The न of one member of a numeral compound after the र्/ष् of another. 8.4.3 पूर्वपदात् संज्ञायामगः gives ṇatva there only in a
     * name (शूर्पणखा, but चर्मनासिकः), and a number is none: त्रयोनवति, चतुर्नवति. षण्णवति is by 8.4.41.
     */
    internal fun acrossNumerals(trigger: dev.panini.derivation.DerivationTerm, target: dev.panini.derivation.DerivationTerm): Boolean =
        trigger.id != target.id && trigger.kind == TermKind.PRATIPADIKA && target.kind == TermKind.PRATIPADIKA &&
            trigger.compositionDomain == dev.panini.derivation.TermCompositionDomain.SANKHYA &&
            target.compositionDomain == dev.panini.derivation.TermCompositionDomain.SANKHYA

    private fun phonologicalPositions(context: DerivationState): List<OwnedVarna> = context.terms.flatMap { term ->
        term.varnas.mapIndexed { index, varna -> OwnedVarna(term, index, varna) }
    }

    private fun List<Varna>.containsSubsequence(needle: List<Varna>): Boolean =
        needle.isNotEmpty() && windowed(needle.size).any { it == needle }

    private val triggers = setOf(Vyanjana.RA, Vyanjana.SSA, Svara.R, Svara.RR)
    private val atRemainder = setOf(Vyanjana.HA, Vyanjana.YA, Vyanjana.VA, Vyanjana.RA)
    private val ku = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA)
    private val pu = setOf(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA)
    // The dental झल्. न् is not one, so 8.3.24 leaves a न् before न् to ṇatva: निषण्ण.
    private val dentalVarga = setOf(Vyanjana.TA, Vyanjana.THA, Vyanjana.DA, Vyanjana.DHA)
    private val bhuvana: List<Varna> = listOf(Vyanjana.BHA, Svara.U, Vyanjana.VA, Svara.A, Vyanjana.NA, Svara.A)
    private val kshubdha: List<Varna> = listOf(Vyanjana.KA, Vyanjana.SSA, Svara.U, Vyanjana.BA, Vyanjana.DHA, Svara.A)
    private data class OwnedVarna(val term: dev.panini.derivation.DerivationTerm, val varnaIndex: Int, val varna: Varna)
    private data class Target(
        val term: dev.panini.derivation.DerivationTerm,
        val varnaIndex: Int,
        val triggerPosition: Int,
        val targetPosition: Int,
    )
}

/** The roots of 8.4.34 by Dhātupāṭha upadeśa: भा, भू, पू (पूङ्, पूञ्), कमि, गमि, प्यायी, वेपृ. */
private val naBhaBhuRoots = setOf("भा", "भू", "पूङ्", "पूञ्", "कमुँ", "गमॢँ", "ओँप्यायीँ", "टुवेपृँ")
private val kshubhnadiRoots = setOf("क्षुभँ", "स्कन्भुँ", "स्कभिँ")
