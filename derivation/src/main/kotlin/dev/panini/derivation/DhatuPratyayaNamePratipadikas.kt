package dev.panini.derivation

import dev.panini.core.KrtAffix
import dev.panini.core.Linga
import dev.panini.core.NominalCategory
import dev.panini.core.SanadiAffix
import dev.panini.core.TaddhitaAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.vyakaranam.lexicon.PratipadikaEntry

/**
 * Dhātus and pratyayas as the sūtras name them, each its own name by 1.1.68 स्वं रूपं
 * शब्दस्याशब्दसंज्ञा. Every stem comes from an existing inventory, never a typed list:
 * - a dhātu by its marker-free form (ब्रू → ब्रुवः, दिव् → दिवः, क्रीड् → क्रीडः), or by an upadeśa that
 *   closes on a consonant it-letter without a nasalised vowel (कृञ् → कृञः);
 * - an affix by its upadeśa (क्त → क्तः, यङ् → यङः).
 * They are masculine, as 2.4.53 ब्रुवो वचिः shows (वचिः, a masculine nominative). A name that is also
 * a svarādi member (यम्, रम्) is left out: 1.1.37 would make it that indeclinable, not the name.
 */
object DhatuPratyayaNamePratipadikas {
    private const val NASALISED = 'ँ'

    fun dhatuNames(): List<String> = DhatuPatha.all.flatMap { dhatu ->
        listOf(dhatu.sourceSurface) + listOf(dhatu.upadesha).filter { NASALISED !in it && it.endsWith("्") }
    }.filter { it.isNotBlank() }.distinct()

    /** Roots in आ, and those in ए, ऐ and ओ, which take आ where no शित् affix follows (6.1.45): श्यै as श्या in 8.2.47 श्योऽस्पर्शे, व्ये as व्या in 6.1.46 न व्यो लिटि. */
    private val rootsInA: Map<String, dev.panini.dhatupatha.Dhatu> by lazy {
        DhatuPatha.all.filter { root -> root.sourceSurface.none(Char::isWhitespace) && root.sourceSurface.last() in "ाेैो" }.reversed().associateBy { it.sourceSurface.dropLast(1) + "ा" }
    }

    fun pratyayaNames(): List<String> = (KrtAffix.entries.map { it.upadesha } + TaddhitaAffix.entries.map { it.upadesha } +
        SanadiAffix.entries.map { it.upadesha }).filter { it.isNotBlank() && NASALISED !in it }.distinct()

    /**
     * Dhātus named with इक् (vārttika इक्श्तिपौ धातुनिर्देशे), each derived by the kṛdanta engine.
     * Only consonant-final roots: the grammar names a vowel-final root with श्तिप् (जयति, not जी).
     */
    fun ikNames(): List<String> = DhatuPatha.all.filter { it.derivationalSurface.removeSuffix("्").lastOrNull()?.let(dev.panini.shiksha.Varnamala::isConsonant) == true }.parallelStream().map { dhatu ->
        runCatching { KrdantaEngine().deriveSourceStem(dhatu.upadesha, KrtAffix.IK.upadesha) }.getOrNull()
            ?.let { it as? KrdantaSourceStem.Productive }?.surface
    }.toList().filterNotNull().distinct()

    /** Upasargas by their upadeśa (नि → नेः, आङ् → आङः, उद् → उदः in 1.3.17, 1.3.20, 1.3.24), masculine likewise. */
    fun upasargaNames(): List<String> = dev.panini.core.Upasarga.entries.map { it.upadesha }

    /** The lakāras (लिटः, लिङः) and the case and verb endings that close on a consonant (ङस् → ङसः), named by their upadeśa. */
    fun lakaraNames(): List<String> = (dev.panini.core.Lakara.entries.map { it.upadesha } + dev.panini.core.SupAffix.entries.map { it.upadesha } + dev.panini.core.TingAffix.entries.map { it.upadesha })
        .filter { NASALISED !in it && it.endsWith("्") }

    fun entries(): List<PratipadikaEntry> = (dhatuNames() + rootsInA.keys + pratyayaNames() + ikNames() + upasargaNames() + lakaraNames()).distinct()
        .filterNot { dev.panini.ganapatha.SvaradiGana.contains(it) }.map { name ->
        // A name behaves as what it names (प्रकृतिवदनुकरणं भवति), so a root in ई or ऊ keeps its इयङ् and उवङ् (6.4.77): भियः, ब्रुवः.
        // One in आ drops it (6.4.140): श्यः, व्यः.
        val root = rootsInA[name] ?: if (name.last() == 'ी' || name.last() == 'ू') DhatuPatha.all.firstOrNull { it.sourceSurface == name } else null
        PratipadikaEntry(name, setOf(Linga.PUMS), categories = setOf(NominalCategory.TECHNICAL_SAMJNA),
            madeWith = if (root == null) emptySet() else setOf(KrtAffix.KVIP.upadesha), madeFrom = root?.id)
    }

    /**
     * Words that decline by rules of their own, named as words (1.1.68): इदमः (2.4.32), अदसः (1.1.12), किमः (5.2.41), नञः (5.4.71). A pronoun used as a
     * name is no सर्वनामन् (Kāśikā on 1.1.27: संज्ञोपसर्जनीभूतास्तु न सर्वादयः), so the rules for the pronoun do not reach it and it declines as any stem in
     * its last consonant. The [PratipadikaEntry.upadesha] keeps the two apart.
     */
    fun wordNames(): List<PratipadikaEntry> = (dev.panini.ganapatha.SarvadiGana.members.map { (it.upadesha ?: it.text).trim() }.filter { it.endsWith("द्") || it.endsWith("म्") || it.endsWith("स्") } + "नञ्").distinct()
        .map { PratipadikaEntry(it, setOf(Linga.PUMS), categories = setOf(NominalCategory.TECHNICAL_SAMJNA), upadesha = it + NAME) } +
        // इत् (1.3.2), the name for a mute sound: टित्, ट्वित्.
        PratipadikaEntry("इत्", setOf(Linga.PUMS), categories = setOf(NominalCategory.TECHNICAL_SAMJNA))

    /** Marks the upadeśa of a word that is spoken of. */
    private const val NAME = "शब्द"
}
