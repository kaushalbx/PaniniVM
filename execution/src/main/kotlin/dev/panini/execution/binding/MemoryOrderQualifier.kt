package dev.panini.execution.binding

import dev.panini.execution.memory.KriyaMemory
import dev.panini.execution.memory.RememberedKriya
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadikaIdentity
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.isRecognizedStriAffix

/** One grammatical ordering modifier shared by phala and kāraka memory queries. */
internal data class MemoryOrderQualifier(
    val pada: Pada? = null,
    val ordinalNumber: Long? = null,
    val previous: Boolean = false,
    val unresolvedOrdinal: Boolean = false,
) {
    val isExplicit: Boolean get() = ordinalNumber != null || previous || unresolvedOrdinal
    private val invalidOrdinal: Boolean get() = unresolvedOrdinal || (ordinalNumber != null && ordinalNumber <= 0)

    fun agreesWith(target: Pada): Boolean {
        if (invalidOrdinal) return false
        if (!isExplicit) return true
        val modifier = pada ?: return false
        return NominalModifierAttachment.analyze(modifier, listOf(target)).unique != null
    }

    fun <T> select(values: List<T>): T? = when {
        invalidOrdinal -> null
        ordinalNumber != null -> if (ordinalNumber in 1L..values.size.toLong()) values[(ordinalNumber - 1).toInt()] else null
        previous -> values.getOrNull(values.lastIndex - 1)
        else -> values.lastOrNull()
    }

    fun select(memory: KriyaMemory, dhatuUpadesha: String): RememberedKriya? =
        if (invalidOrdinal) null
        else if (ordinalNumber != null) memory.ordinalKriya(ordinalNumber, dhatuUpadesha)
        else memory.latestKriya(dhatuUpadesha, offset = if (previous) 1 else 0)

    fun select(memory: KriyaMemory, actionIdentity: dev.panini.core.ActionIdentity): RememberedKriya? =
        select(memory.matchingActions(actionIdentity))
}

internal object MemoryOrderQualifierResolver {
    /** Free order is safe only when the remaining phrase contains ordering modifiers alone. */
    fun forHead(target: Pada, action: Pada, padas: List<Pada>, singleHead: Boolean): MemoryOrderQualifier {
        val targetSup = (target as? dev.panini.vyakaranam.ast.SupBearingPada)?.sup
        fun separateDestination(pada: Pada?): Boolean {
            val slots = (pada as? dev.panini.vyakaranam.ast.SupBearingPada)?.sup?.affixCandidates.orEmpty()
            return targetSup != null && !targetSup.supports(dev.panini.core.Vibhakti.CHATURTHI) &&
                slots.isNotEmpty() && slots.all { it.vibhakti == dev.panini.core.Vibhakti.CHATURTHI }
        }
        val adjacent = inPhrase(target, padas, ::separateDestination)
        val candidates = padas.filter {
            it !== target && it !== action && it !is dev.panini.vyakaranam.ast.TingantaPada
        }.filterNot(::separateDestination).map(::from)
        // A separate case-marked argument (e.g. पूर्वाय as destination) must not
        // compete with an ordinal merely because its stem is पूर्व.
        return if (singleHead && candidates.isNotEmpty() && candidates.all { it.isExplicit }) {
            candidates.singleOrNull() ?: MemoryOrderQualifier(unresolvedOrdinal = true)
        } else adjacent
    }

    /**
     * प्रथमं कर्म: the ordering word of a head is the one in its own phrase, i.e. agreeing with it. An ordering word directly
     * before the head that fails to agree is still returned, so the disagreement is reported rather than ignored.
     */
    fun inPhrase(target: Pada, padas: List<Pada>, excluded: (Pada?) -> Boolean = { false }): MemoryOrderQualifier {
        val phrased = HistoryPhrase.before(target, padas).modifiers.map(::from).filter { it.isExplicit }
        val preceding = before(target, padas)
        return when {
            phrased.size > 1 -> MemoryOrderQualifier(unresolvedOrdinal = true)
            phrased.size == 1 -> phrased.single()
            preceding.isExplicit && !excluded(preceding.pada) -> preceding
            else -> agreeingElsewhere(target, padas, excluded)
        }
    }

    /**
     * फलं प्रथमं मुद्रय: samānādhikaraṇya, not position, joins an adjective to its noun, so one ordering word that agrees
     * with the head qualifies it wherever it stands. Two such words, or one agreeing with another फल too, stay unclaimed.
     */
    private fun agreeingElsewhere(target: Pada, padas: List<Pada>, excluded: (Pada?) -> Boolean): MemoryOrderQualifier {
        val heads = padas.filter { it is SubantaPada && PhalaReference.isReference(it) }
        if (heads.size != 1 || heads.single() !== target) return MemoryOrderQualifier()
        return padas.filter { it !== target && it !is dev.panini.vyakaranam.ast.TingantaPada && !excluded(it) }
            .map(::from).filter { it.isExplicit && HistoryPhrase.agrees(it.pada!!, target) }
            .singleOrNull() ?: MemoryOrderQualifier()
    }

    /** With several history heads, an ordering word in no head's phrase could qualify any of them. */
    fun requireClaimed(heads: List<Pada>, padas: List<Pada>) {
        if (heads.size < 2) return
        val claimed = heads.flatMap { HistoryPhrase.before(it, padas).modifiers }
        val stray = padas.filter { pada ->
            pada !is dev.panini.vyakaranam.ast.TingantaPada && heads.none { it === pada } && claimed.none { it === pada } &&
                from(pada).isExplicit && heads.any { HistoryPhrase.agrees(pada, it) }
        }
        if (stray.isNotEmpty()) HistoryPhrase.ambiguous(
            "Ambiguous ordering qualifier: ${stray.joinToString { it.sourceText }} stands in no history phrase and " +
                "could qualify any of ${heads.joinToString { it.sourceText }}; write it directly before its head.", stray)
    }

    fun before(target: Pada, padas: List<Pada>): MemoryOrderQualifier {
        val pada = padas.getOrNull(padas.indexOfFirst { it === target } - 1)
        return from(pada)
    }

    fun from(pada: Pada?): MemoryOrderQualifier {
        val ordinalNumber = pada?.let {
            runCatching { dev.panini.execution.PuranaPratyayaResolver.semanticValue(it)?.value }.getOrNull()
        }
        val nominal = (pada as? SubantaPada)?.pratipadika as? MulaPratipadika
        val purva = nominal?.lexicalIdentity == MulaPratipadikaIdentity.PURVA
        val derivedPurva = purva && nominal.vikaras.any {
            !it.isRecognizedStriAffix
        }
        val previous = purva && !derivedPurva
        val derivedOrdinal = nominal?.lexicalIdentity?.ordinalValue != null &&
            nominal.lexicalOrdinalValue == null
        return MemoryOrderQualifier(
            pada, ordinalNumber, previous,
            unresolvedOrdinal = derivedOrdinal || derivedPurva ||
                (pada is dev.panini.vyakaranam.ast.SankhyaPuranaPada && ordinalNumber == null),
        )
    }
}
