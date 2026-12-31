package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.KrtAffix
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.SanadiAffix
import dev.panini.core.TingAffix
import dev.panini.core.Vacana
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas

/**
 * Reads off a finished verb or kṛt word the steps by which its accent is settled: the root, the sanādi affix, the vikaraṇa
 * and the ending (or the kṛt affix). It only says what stands where; the accent sūtras decide. Returns null where the word is
 * not one of these, or has an udātta augment (अट्, आट्), which settles it at once.
 */
internal object SvaraSteps {
    private val doubling = setOf("6.1.8", "6.1.9", "6.1.10")
    private val abhyasaDropped = setOf("6.4.120", "6.4.121", "6.4.122", "6.4.123", "6.4.124", "6.4.125")
    /** जक्षित्यादयः षट् (6.1.6), which count as doubled: जक्ष्, जागृ, दरिद्रा, चकास्, शास्, दीधी, वेवी. */
    private val jakshityadi = setOf("02.0066", "02.0067", "02.0068", "02.0069", "02.0070", "02.0071", "02.0072")
    /** भी, ह्री, भृ, हु, मद्, जन्, धन्, दरिद्रा, जागृ (6.1.192). */
    private val bhyadi = setOf("03.0001", "03.9901", "03.0002", "03.0003", "03.0006", "04.0105", "03.0025", "03.0024", "02.0068", "02.0067")
    /** ञिष्वप्, श्वस्, अन् and हिंस् (6.1.188). */
    private val svapadi = setOf("02.0063", "02.0064", "02.0065", "07.0019")
    /** अह्न्विङोः (6.1.186): ह्नुङ् and इङ्. */
    private val hnving = setOf("02.0077", "02.0041")

    private fun vowels(text: String) = text.toVarnas().count { it is Svara }

    fun of(state: DerivationState): List<SvaraStep>? {
        val context = state.effectiveContext
        val root = state.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        val entry = root.sourceDhatuId?.let { DhatuPatha.find(it) } ?: return null
        if (state.allEffectiveTerms.any { it.upadesha == "आम्" } || state.droppedTerms.any { it.upadesha == "आम्" }) return null
        // आय, ईयङ्, णिङ् of 3.1.28–3.1.30 are not worked out.
        if ((state.allEffectiveTerms + state.droppedTerms).any { it.hasCurrentAffix(SanadiAffix.IYANG) || it.hasCurrentAffix(SanadiAffix.AYA) || it.upadesha == "णिङ्" }) return null
        val total = state.terms.sumOf { term -> term.varnas.count { it is Svara } }
        if (total == 0) return null
        val hasTin = (state.allEffectiveTerms + state.droppedTerms).any { it.sourceTingAffix != null }
        return when {
            context.rupa.lakara != null && hasTin -> tinanta(state, entry, total)
            context.rupa.lakara == null || context.requestedKrt.isNotEmpty() -> krdanta(state, entry, total)
            else -> null
        }
    }

    /** The root's vowels as they stand in the word: an अदन्त चुरादि root has lost its final अ (6.4.48). */
    private fun rootVowels(entry: Dhatu): Int = vowels(entry.derivationalSurface) -
        (if (entry.gana == DhatuGana.CURADI && entry.upadesha.toVarnas().lastOrNull() == Svara.A && vowels(entry.derivationalSurface) > 1) 1 else 0)

    private fun step(name: String, start: Int, first: Int, last: Int = first, before: Int = first - 1, vararg marks: SvaraMark, prescribedBy: String? = null) =
        SvaraStep(name, start, first, last, before, marks.toSet(), prescribedBy)

    private fun tinanta(state: DerivationState, entry: Dhatu, total: Int): List<SvaraStep>? {
        val rupa = state.effectiveContext.rupa
        val lakara = rupa.lakara ?: return null
        // अट् and आट् are udātta (6.4.71–6.4.72); without them (6.4.74) only a stem in सिच् is worked out.
        if (lakara in setOf(Lakara.LANG, Lakara.LUNG, Lakara.LRNG, Lakara.LET)) return if (lakara == Lakara.LUNG && "6.4.74" in state.appliedSutras) canganta(state, entry, total) ?: sijanta(state, entry, total) else null
        // Endings that are not the tiṅ asked for (वेद, आह) or have an ईट् before them (स्तवीति) are not worked out.
        if (state.appliedSutras.any { it in setOf("3.4.83", "3.4.84", "7.4.65", "7.3.95") }) return null
        val affix = TingAffix.select(rupa.purusha ?: return null, rupa.vacana ?: return null, rupa.pada?.takeIf { it != PadaType.UBHAYAPADA } ?: return null) ?: return null
        val sanadi = state.effectiveContext.requestedSanadi
        val luk = state.droppedTerms.any { it.upadesha == "यङ्" && it.droppedBySutra == "2.4.74" }
        val abhyasa = state.terms.firstOrNull { it.id == "abhyasa" }?.varnas?.count { it is Svara }
            ?: if (state.appliedSutras.any { it in doubling } && state.appliedSutras.none { it in abhyasaDropped } && entry.sourceVarnas.first() !is Svara) 1 else 0
        val rootLast = (abhyasa + rootVowels(entry) - 1).coerceIn(0, total - 1)
        val steps = mutableListOf(step(entry.upadesha, 0, rootLast, marks = arrayOf(SvaraMark.DHATU)))
        if (lakara == Lakara.LIT) return steps + lit(state, affix, total)

        val passive = rupa.prayoga != null && rupa.prayoga != Prayoga.KARTARI
        val sarvadhatuka = lakara in setOf(Lakara.LAT, Lakara.LOT) || lakara == Lakara.LING && !state.effectiveContext.isAshirling
        // सन् is nit (6.1.197); णिच् and यङ् make a new dhātu, accented on its end (3.1.32, 6.1.162).
        var stem = rootLast
        if ("सन्" in sanadi) { steps += step("सन्", 0, rootLast + 1, marks = arrayOf(SvaraMark.NNIT)); stem = 0 }
        else if ("यङ्" in sanadi && !luk || "णिच्" in sanadi || entry.gana == DhatuGana.CURADI) {
            stem = (rootLast + 1).coerceAtMost(total - 1)
            if (!passive || "यङ्" in sanadi) steps += step(if ("यङ्" in sanadi) "यङन्त" else "णिजन्त", 0, stem, marks = arrayOf(SvaraMark.DHATU)) else stem = rootLast
        }
        if (!sarvadhatuka && lakara != Lakara.LING) return steps + future(lakara, affix, total)
        if (lakara == Lakara.LING && !sarvadhatuka) return steps + ashir(affix, total)

        val derived = sanadi.isNotEmpty() && !luk || entry.gana == DhatuGana.CURADI
        // श्रु has श्नु (3.1.74), and the roots of 3.1.70 may have the vikaraṇa of another gaṇa: शृ॒णोति॑, त्रस॑ति.
        val gana = if (luk) DhatuGana.ADADI else if (state.appliedSutras.any { it == "3.1.74" || it == "3.1.75" || it == "3.1.76" || it == "3.1.82" }) DhatuGana.SVADI else if ("3.1.80" in state.appliedSutras) DhatuGana.TANADI
            else if ("3.1.70" in state.appliedSutras) (if (entry.gana == DhatuGana.DIVADI) DhatuGana.BHVADI else DhatuGana.DIVADI) else entry.gana
        // The stem is taught ending in अ: शप्, श्यन्, श, or यक्.
        val adupadesha = passive || derived || gana in setOf(DhatuGana.BHVADI, DhatuGana.DIVADI, DhatuGana.TUDADI)
        when {
            passive -> {
                stem = (rootLast + 1).coerceAtMost(total - 1)
                // उपदेशे: लू, and जन्, सन्, खन् with the आ of 6.4.43. The speaker states that the object is spoken of as the agent.
                val ajanta = entry.derivationalSurface.toVarnas().last() is Svara || "6.4.43" in state.appliedSutras
                steps += if (ajanta && !derived && DerivationalEnvironment.KARMAKARTR in state.effectiveContext.environments) step("यक्", 0, stem, marks = arrayOf(SvaraMark.KARTRYAK)) else step("यक्", 0, stem)
            }
            derived || gana == DhatuGana.BHVADI -> steps += step("शप्", 0, (stem + 1).coerceAtMost(total - 1), marks = arrayOf(SvaraMark.PIT_OR_SUP))
            gana == DhatuGana.DIVADI -> steps += step("श्यन्", 0, (rootLast + 1).coerceAtMost(total - 1), marks = arrayOf(SvaraMark.NNIT))
            gana == DhatuGana.TUDADI -> steps += step("श", 0, (rootLast + 1).coerceAtMost(total - 1))
            gana in setOf(DhatuGana.SVADI, DhatuGana.TANADI, DhatuGana.KRYADI, DhatuGana.RUDHADI) -> {
                stem = (rootLast + 1).coerceAtMost(total - 1)
                steps += step(mapOf(DhatuGana.SVADI to "श्नु", DhatuGana.TANADI to "उ", DhatuGana.KRYADI to "श्ना", DhatuGana.RUDHADI to "श्नम्").getValue(gana), 0, stem)
            }
        }
        val name = affix.upadesha
        if (adupadesha) return steps + step(name, 0, total - 1, marks = arrayOf(SvaraMark.LASARVADHATUKA_ANUDATTA))

        // The other sārvadhātuka stems meet the ending itself.
        if (lakara == Lakara.LING && affix.pada == PadaType.PARASMAIPADA) {
            val yas = if (affix in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP, TingAffix.JHI)) total - 1 else total - 2
            return steps + step("यासुट्", 0, yas, prescribedBy = "3.4.103")
        }
        val length = endingVowels(lakara, affix)
        val first = (total - length).coerceAtLeast(0)
        val pit = lakara != Lakara.LING && (affix in setOf(TingAffix.TIP, TingAffix.MIP) || lakara == Lakara.LAT && affix == TingAffix.SIP || lakara == Lakara.LOT && affix.purusha == Purusha.UTTAMA)
        val abhyasta = luk || entry.gana == DhatuGana.JUHOTYADI || entry.id in jakshityadi
        val nighata = entry.pada == PadaType.ATMANEPADA && entry.id !in hnving && !luk
        val ajadi = affix == TingAffix.JHI || affix in setOf(TingAffix.ATAM, TingAffix.JHA, TingAffix.ATHAM) || lakara == Lakara.LAT && affix == TingAffix.IT
        return steps + when {
            abhyasta && pit && !luk && entry.id in bhyadi -> step(name, 0, first, total - 1, first - 1, SvaraMark.BHYADI_PIT, SvaraMark.PIT_OR_SUP)
            abhyasta && (pit || nighata) -> step(name, 0, first, total - 1, first - 1, SvaraMark.ABHYASTA_ANUDATTA)
            abhyasta && ajadi -> step(name, 0, first, total - 1, first - 1, SvaraMark.ABHYASTA_AJADI)
            pit -> step(name, 0, first, total - 1, first - 1, SvaraMark.PIT_OR_SUP)
            // स्वप॑न्ति or स्व॒पन्ति॑: an ending with इट् (स्वपितः) does not begin with a vowel.
            ajadi && entry.id in svapadi -> step(name, 0, first, total - 1, first - 1, SvaraMark.SVAPADI_AJADI)
            nighata -> step(name, 0, first, total - 1, first - 1, SvaraMark.LASARVADHATUKA_ANUDATTA)
            else -> step(name, 0, first, total - 1)
        }
    }

    /** A stem in चङ् (6.1.218): the accent is on the चङ्, or on the vowel before it. The ending is anudātta (6.1.186). */
    private fun canganta(state: DerivationState, entry: Dhatu, total: Int): List<SvaraStep>? {
        if ((state.allEffectiveTerms + state.droppedTerms).none { it.upadesha == "चङ्" }) return null
        val rupa = state.effectiveContext.rupa
        val affix = TingAffix.select(rupa.purusha ?: return null, rupa.vacana ?: return null, rupa.pada?.takeIf { it != PadaType.UBHAYAPADA } ?: return null) ?: return null
        val ending = when (affix) { TingAffix.TIP, TingAffix.SIP, TingAffix.MIP, TingAffix.JHI, TingAffix.IT -> 0; TingAffix.VAHI, TingAffix.MAHING -> 2; else -> 1 }
        val at = (total - 1 - ending).coerceAtLeast(0)
        val steps = listOf(step(entry.upadesha, 0, (at - 1).coerceAtLeast(0), marks = arrayOf(SvaraMark.DHATU)), step("चङ्", 0, at, marks = arrayOf(SvaraMark.CANG)))
        return if (ending == 0) steps else steps + step(affix.upadesha, 0, total - 1, marks = arrayOf(SvaraMark.LASARVADHATUKA_ANUDATTA))
    }

    /** A stem in सिच् (6.1.187): the accent is on its first vowel, or else on the इट्, or on the ending where there is none. */
    private fun sijanta(state: DerivationState, entry: Dhatu, total: Int): List<SvaraStep>? {
        val terms = state.allEffectiveTerms + state.droppedTerms
        // अगात्, अकृत by 2.4.77–2.4.79: the सिच् that luk takes away leaves no stem in सिच्.
        if (terms.none { it.upadesha == "सिँच्" && it.droppedBySutra?.startsWith("2.4.") != true }) return null
        val rupa = state.effectiveContext.rupa
        val affix = TingAffix.select(rupa.purusha ?: return null, rupa.vacana ?: return null, rupa.pada?.takeIf { it != PadaType.UBHAYAPADA } ?: return null) ?: return null
        val ending = if (affix in setOf(TingAffix.ATAM, TingAffix.ATHAM, TingAffix.JHA, TingAffix.VAHI, TingAffix.MAHING)) 2 else 1
        // Before the ईट् of लावीत् the इट् has become one vowel with it.
        val it = if (terms.any { term -> term.upadesha == "इट्" } && affix != TingAffix.TIP && affix != TingAffix.SIP) 1 else 0
        val first = (total - ending - it).coerceAtLeast(0)
        return listOf(step(entry.upadesha, 0, first, marks = arrayOf(SvaraMark.DHATU)), step("सिच्", 0, first, total - 1, marks = arrayOf(SvaraMark.SIJANTA)))
    }

    /** How many vowels a sārvadhātuka ending has after a stem not in अ. */
    private fun endingVowels(lakara: Lakara, affix: TingAffix): Int = when (affix) {
        TingAffix.JHI, TingAffix.ATAM, TingAffix.ATHAM -> 2
        TingAffix.JHA -> if (lakara == Lakara.LING) 1 else 2
        TingAffix.MIP, TingAffix.VAS, TingAffix.MAS -> if (lakara == Lakara.LOT) 2 else 1
        TingAffix.VAHI, TingAffix.MAHING -> if (lakara == Lakara.LOT) 3 else 2
        else -> 1
    }

    private fun lit(state: DerivationState, affix: TingAffix, total: Int): SvaraStep {
        val last = total - 1
        return when (affix) {
            // णल् and थल् are लित्; the औ of 7.1.34 has the root's आ in it, and is itself that vowel.
            TingAffix.TIP, TingAffix.MIP -> step("णल्", 0, last, before = if (state.terms.last { it.varnas.isNotEmpty() }.varnas.last() == Svara.AU) last else last - 1, marks = arrayOf(SvaraMark.LIT))
            TingAffix.SIP -> if ((state.allEffectiveTerms + state.droppedTerms).any { it.upadesha == "इट्" })
                step("थल्", 0, last - 1, last, (last - 2).coerceAtLeast(0), SvaraMark.SET_THAL) else step("थल्", 0, last, before = last - 1, marks = arrayOf(SvaraMark.LIT))
            TingAffix.JHA -> step("इरेच्", 0, last - 1, last, marks = arrayOf(SvaraMark.CIT))
            TingAffix.TAS, TingAffix.THAS, TingAffix.ATAM, TingAffix.ATHAM, TingAffix.VAHI, TingAffix.MAHING -> step(affix.upadesha, 0, last - 1, last)
            else -> step(affix.upadesha, 0, last)
        }
    }

    /** लुट् has तास्, लृट् has स्य, and after either the ending is anudātta (6.1.186). */
    private fun future(lakara: Lakara, affix: TingAffix, total: Int): List<SvaraStep> {
        val anudatta = step(affix.upadesha, 0, total - 1, marks = arrayOf(SvaraMark.LASARVADHATUKA_ANUDATTA))
        if (lakara == Lakara.LRT) {
            val sya = when (affix) { TingAffix.IT -> total - 1; TingAffix.VAHI, TingAffix.MAHING -> total - 3; else -> total - 2 }
            return listOf(step("स्य", 0, sya), anudatta)
        }
        // डा drops the आस् of तास् (6.4.143), whose udātta then falls on डा.
        if (affix == TingAffix.TIP || affix == TingAffix.TA) return listOf(step("तास्", 0, total - 1), step("डा", 0, total - 1, marks = arrayOf(SvaraMark.UDATTA_LOPA)))
        val tas = if (affix in setOf(TingAffix.ATHAM, TingAffix.VAHI, TingAffix.MAHING)) total - 3 else total - 2
        return listOf(step("तास्", 0, tas), anudatta)
    }

    private fun ashir(affix: TingAffix, total: Int): SvaraStep = when {
        affix.pada == PadaType.PARASMAIPADA -> step("यासुट्", 0,
            if (affix in setOf(TingAffix.TIP, TingAffix.SIP, TingAffix.MIP)) total - 1 else total - 2, prescribedBy = "3.4.103")
        else -> step(affix.upadesha, 0, total - (if (affix in setOf(TingAffix.ATAM, TingAffix.ATHAM, TingAffix.VAHI, TingAffix.MAHING)) 2 else 1), total - 1)
    }

    private class Krt(val vowels: Int, vararg val marks: SvaraMark)

    private val krtAffixes = mapOf(
        KrtAffix.KTA to Krt(1), KrtAffix.KTAVATU to Krt(2), KrtAffix.KTVA to Krt(1), KrtAffix.KVASU to Krt(1),
        KrtAffix.LYAP to Krt(1, SvaraMark.LIT), KrtAffix.NVUL to Krt(2, SvaraMark.LIT), KrtAffix.LYUT to Krt(2, SvaraMark.LIT),
        KrtAffix.NAMUL to Krt(1, SvaraMark.LIT, SvaraMark.NAMUL),
        KrtAffix.TUMUN to Krt(1, SvaraMark.NNIT), KrtAffix.KTIN to Krt(1, SvaraMark.NNIT), KrtAffix.GHAN to Krt(1, SvaraMark.NNIT),
        KrtAffix.TAVYAT to Krt(2, SvaraMark.TIT), KrtAffix.NYAT to Krt(1, SvaraMark.TIT), KrtAffix.YAT to Krt(1, SvaraMark.TIT),
        KrtAffix.ANIYAR to Krt(3, SvaraMark.RIT), KrtAffix.TRC to Krt(1, SvaraMark.CIT), KrtAffix.AP to Krt(1, SvaraMark.PIT_OR_SUP),
    )

    private fun krdanta(state: DerivationState, entry: Dhatu, total: Int): List<SvaraStep>? {
        val affix = state.effectiveContext.requestedKrt.mapNotNull(KrtAffix::fromUpadesha).filter { it in krtAffixes }
            .let { all -> if (KrtAffix.LYAP in all || state.terms.any { it.matchesAffix(KrtAffix.LYAP) }) KrtAffix.LYAP else all.singleOrNull() } ?: return null
        val krt = krtAffixes.getValue(affix)
        val dropped = state.droppedTerms; val effective = state.allEffectiveTerms
        val nic = (effective + dropped).any { it.matchesAffix(SanadiAffix.NIC) } && "6.4.51" !in state.appliedSutras
        val it = (effective + dropped).any { term -> term.upadesha == "इट्" }
        val abhyasa = if (affix == KrtAffix.KVASU && state.appliedSutras.any { number -> number in doubling } && state.appliedSutras.none { number -> number in abhyasaDropped }) 1 else 0
        // The kṛt word proper, without a gati before it.
        val core = (abhyasa + rootVowels(entry) + (if (it) 1 else 0) + (if (nic) 1 else 0) + krt.vowels).coerceAtMost(total)
        val gati = effective.any { term -> state.samjnas.any { s -> s.targetId == term.id && s.samjna == dev.panini.shiksha.Samjna.UPASARGA } } ||
            dropped.any { term -> state.samjnas.any { s -> s.targetId == term.id && s.samjna == dev.panini.shiksha.Samjna.UPASARGA } }
        val start = if (gati) total - core else 0
        val first = total - krt.vowels
        val marks = buildSet {
            addAll(krt.marks)
            val hasAa = state.terms.flatMap { term -> term.varnas }.let { sounds ->
                val from = sounds.withIndex().filter { (_, v) -> v is Svara }.map { (i, _) -> i }[start]
                sounds.drop(from).dropLast(1).any { v -> v == Svara.AA } }
            if (affix == KrtAffix.GHAN && (hasAa || entry.id == "01.1145")) add(SvaraMark.KARSHADI_GHAN)
            if (affix == KrtAffix.YAT && total - start == 2) add(SvaraMark.DVYAC_YAT)
        }
        val steps = listOf(
            SvaraStep(entry.upadesha, start, start, (start + abhyasa + rootVowels(entry) - 1).coerceAtMost(total - 1), start - 1, setOf(SvaraMark.DHATU)),
            SvaraStep(affix.upadesha, start, first, total - 1, (first - 1).coerceAtLeast(start), marks))
        if (!gati) return steps
        val upasarga = state.terms.firstOrNull { term -> term.id == "upasarga_1" }?.upadesha
        val gatiVowel = upasarga?.let(::upasargaVowel) ?: 0
        val mark = when (affix) {
            KrtAffix.KTA -> SvaraMark.GATI_KTA
            KrtAffix.TUMUN, KrtAffix.KTIN -> SvaraMark.GATI_TADI_NIT
            KrtAffix.GHAN, KrtAffix.AP -> SvaraMark.THATHADI
            else -> SvaraMark.GATI_KRT
        }
        return steps + SvaraStep(upasarga ?: "गति", 0, 0, total - 1, gatiVowel, setOf(mark))
    }
}
