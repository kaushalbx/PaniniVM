package dev.panini.derivation

import dev.panini.core.KrtAffix
import dev.panini.core.Linga
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import dev.panini.unadipatha.conditionedRootVarnas
import dev.panini.vyakaranam.lexicon.PratipadikaEntry

/** Stems the kṛt sūtras make, taken whole from the roots: action nouns in अप्, नङ् and the like (भव, यत्न; with an upasarga आगम, संग्रह: 3.3.57–3.3.90), agents in अच् (चर); तादृश and its like in कञ् (3.2.60), the participles भवत् and सत्, and Uṇādi words. */
object TaughtAdjectives {
    private val MASCULINE = setOf("अप्", "नङ्", "नन्", "अच्", "घ")
    private val unadiEngine = ThreadLocal.withInitial { DerivationEngine(dev.panini.ashtadhyayi.Ashtadhyayi.executableSutras) }
    private val BOTH = setOf(Linga.PUMS, Linga.NAPUMSAKA)

    fun entries(): List<PratipadikaEntry> {
        val drsh = listOf("तद्", "यद्", "एतद्", "इदम्", "किम्", "समान", "अन्य").flatMap { before ->
            KrtSenseEngine().deriveAll(KrtSenseRequest("दृश्", DerivationalMeaning.KARTR, before, UpapadaRelation.SUP)).map { it.stem }
        }.filter { it.last() in 'क'..'ह' }.map { PratipadikaEntry(it, BOTH) }
        // भवत् and सत्, whose शतृ gives them नुम् (7.1.70): भवन्तः, सन्तः.
        val participles = listOf("भवत्", "सत्").map { PratipadikaEntry(it, setOf(Linga.PUMS), lingaPratyaya = KrtAffix.SHATR.upadesha) }
        // Words the Uṇādi sūtras derive and whose gender their own vṛtti gives: क्षुद्र, शिरस्.
        val unadi = dev.panini.unadipatha.UnadiPatha.executableSutras.flatMap { sutra -> sutra.roots.map { sutra to it } }.parallelStream().map { (sutra, root) ->
            runCatching {
                val sounds = requireNotNull(sutra.conditionedRootVarnas(root))
                unadiEngine.get().derive(dev.panini.unadipatha.UnadiDerivationBridge.createInitialState(root, sutra.matchFor(root), sounds)).final.surface
            }.getOrNull()
        }.toList().filterNotNull().distinct().mapNotNull { stem -> dev.panini.derivation.lexicon.UnadiLingaAttestations.find(stem)?.let { PratipadikaEntry(stem, it.lingas) } }
            .filter { it.text.last() in 'क'..'ह' || it.text.endsWith("ि") || it.text.endsWith("ु") || it.text.dropLast(2).lastOrNull() in 'क'..'ह' && it.text.endsWith("स्") }
        val senses = ThreadLocal.withInitial { KrtSenseEngine() }
        fun made(request: KrtSenseRequest) = runCatching { senses.get().deriveAll(request) }.getOrDefault(emptyList()).filter { it.affix in MASCULINE }.map { it.stem }
        val nouns = DhatuPatha.all.map { it.id }.parallelStream().map { root ->
            made(KrtSenseRequest(root, DerivationalMeaning.BHAVA)) + made(KrtSenseRequest(root, DerivationalMeaning.KARTR))
        }.toList().flatten()
        // विदुर, नश्वर, शोचन: the habit words of 3.2.134–3.2.177 qualify a noun.
        val habits = DhatuPatha.all.map { it.id }.parallelStream().map { root ->
            runCatching { senses.get().deriveAll(KrtSenseRequest(root, DerivationalMeaning.TACCHILYA)) }.getOrDefault(emptyList()).filter { it.affix != "तृन्" && it.stem.last() in 'क'..'ह' }.map { it.stem }
        }.toList().flatten().distinct().map { PratipadikaEntry(it, BOTH) }
        // 3.3.57 ॠदोरप्, 3.3.58 ग्रहवृदृनिश्चिगमश्च: the roots whose अप् is wanted with an upasarga.
        val takesAp = DhatuPatha.all.filter { root -> runCatching { root.derivationalSurface.let { it in setOf("गम्", "ग्रह्") || it.toVarnas().last() in setOf(Svara.U, Svara.UU, Svara.RR) } }.getOrDefault(false) }
        val prefixed = takesAp.parallelStream().map { root -> dev.panini.core.Upasarga.entries.flatMap { made(KrtSenseRequest(root.id, DerivationalMeaning.BHAVA, upasargas = listOf(it.upadesha))) } }.toList().flatten()
        return drsh + participles + unadi + habits + (nouns + prefixed).distinct().filter { it.last() in 'क'..'ह' }.map { PratipadikaEntry(it, setOf(Linga.PUMS)) }
    }
}
