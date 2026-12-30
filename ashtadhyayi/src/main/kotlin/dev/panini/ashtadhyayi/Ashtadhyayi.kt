package dev.panini.ashtadhyayi

import dev.panini.ashtadhyayi.adhyaya1.pada1.Adhyaya1Pada1
import dev.panini.ashtadhyayi.adhyaya1.pada2.Adhyaya1Pada2
import dev.panini.ashtadhyayi.adhyaya1.pada3.Adhyaya1Pada3
import dev.panini.ashtadhyayi.adhyaya1.pada4.Adhyaya1Pada4
import dev.panini.ashtadhyayi.adhyaya2.pada1.Adhyaya2Pada1
import dev.panini.ashtadhyayi.adhyaya2.pada2.Adhyaya2Pada2
import dev.panini.ashtadhyayi.adhyaya2.pada3.Adhyaya2Pada3
import dev.panini.ashtadhyayi.adhyaya2.pada4.Adhyaya2Pada4
import dev.panini.ashtadhyayi.adhyaya3.pada1.Adhyaya3Pada1
import dev.panini.ashtadhyayi.adhyaya3.pada2.Adhyaya3Pada2
import dev.panini.ashtadhyayi.adhyaya3.pada3.Adhyaya3Pada3
import dev.panini.ashtadhyayi.adhyaya3.pada4.Adhyaya3Pada4
import dev.panini.ashtadhyayi.adhyaya4.pada1.Adhyaya4Pada1
import dev.panini.ashtadhyayi.adhyaya4.pada2.Adhyaya4Pada2
import dev.panini.ashtadhyayi.adhyaya4.pada3.Adhyaya4Pada3
import dev.panini.ashtadhyayi.adhyaya4.pada4.Adhyaya4Pada4
import dev.panini.ashtadhyayi.adhyaya5.pada2.Adhyaya5Pada2
import dev.panini.ashtadhyayi.adhyaya5.pada3.Adhyaya5Pada3
import dev.panini.ashtadhyayi.adhyaya6.pada1.Adhyaya6Pada1
import dev.panini.ashtadhyayi.adhyaya6.pada3.Adhyaya6Pada3
import dev.panini.ashtadhyayi.adhyaya6.pada4.Adhyaya6Pada4
import dev.panini.ashtadhyayi.adhyaya7.pada1.Adhyaya7Pada1
import dev.panini.ashtadhyayi.adhyaya7.pada2.Adhyaya7Pada2
import dev.panini.ashtadhyayi.adhyaya7.pada3.Adhyaya7Pada3
import dev.panini.ashtadhyayi.adhyaya7.pada4.Adhyaya7Pada4
import dev.panini.ashtadhyayi.adhyaya8.pada2.Adhyaya8Pada2
import dev.panini.ashtadhyayi.adhyaya8.pada3.Adhyaya8Pada3
import dev.panini.ashtadhyayi.adhyaya8.pada4.Adhyaya8Pada4
import dev.panini.derivation.DerivationSutra
import dev.panini.ganapatha.Gana
import dev.panini.pratyahara.PratyaharaEngine
import dev.panini.sutra.*

object Ashtadhyayi {
    /** The pāṭha of the Kāśikā, whose numbers the files use: 351, 268, 631, 635, 555, 736, 438 and 369 sūtras in its eight books. Counts of 3,959 and the like leave out some that it reads. */
    const val expectedSutraCount: Int = 3983
    val pratyaharaEngine = PratyaharaEngine()

    private val implementedSutras: List<Sutra<*, *>> = listOf(
        Adhyaya1Pada1.sutras, Adhyaya1Pada2.sutras, Adhyaya1Pada3.sutras, Adhyaya1Pada4.sutras,
        Adhyaya2Pada1.sutras, Adhyaya2Pada2.sutras, Adhyaya2Pada3.sutras, Adhyaya2Pada4.sutras,
        Adhyaya3Pada1.sutras, Adhyaya3Pada2.sutras, Adhyaya3Pada3.sutras, Adhyaya3Pada4.sutras, Adhyaya4Pada1.sutras,
        Adhyaya4Pada2.sutras,
        Adhyaya4Pada3.sutras,
        Adhyaya4Pada4.sutras,
        dev.panini.ashtadhyayi.adhyaya5.pada1.Adhyaya5Pada1.sutras,
        Adhyaya5Pada2.sutras,
        Adhyaya5Pada3.sutras,
        dev.panini.ashtadhyayi.adhyaya5.pada4.Adhyaya5Pada4.sutras,
        Adhyaya6Pada1.sutras, Adhyaya6Pada3.sutras, Adhyaya6Pada4.sutras, Adhyaya7Pada1.sutras, Adhyaya7Pada2.sutras,
        Adhyaya7Pada3.sutras, Adhyaya7Pada4.sutras, Adhyaya8Pada2.sutras, Adhyaya8Pada3.sutras, Adhyaya8Pada4.sutras,
        dev.panini.ashtadhyayi.adhyaya6.pada2.Adhyaya6Pada2.sutras, dev.panini.ashtadhyayi.adhyaya8.pada1.Adhyaya8Pada1.sutras,
    ).flatten()
    private val numbered = Regex("[1-8]\\.[1-4]\\.[0-9]+")
    val cataloguedSutras: List<Sutra<*, *>> = implementedSutras.filter { numbered.matches(it.number) }

    /** Attested extensions have their own source and never inflate canonical pāṭha counts. */
    val vartikas: List<Sutra<*, *>> = listOf(dev.panini.ashtadhyayi.vartika.ChatvamAmiVartika,
        dev.panini.ashtadhyayi.vartika.KharpareShariVisargaLopaVartika, dev.panini.ashtadhyayi.vartika.IkShtipauDhatuNirdesheVartika,
        dev.panini.ashtadhyayi.vartika.KvibVaciPracchiDirghaVartika, dev.panini.ashtadhyayi.vartika.DyutigamijuhotinamDveVartika) +
        // Those kept beside the sūtra they are read on: 6.3.109-v1, 8.3.5-v1 ….
        implementedSutras.filterNot { numbered.matches(it.number) }
    val yogavibhagas: List<Sutra<*, *>> = listOf(dev.panini.ashtadhyayi.yogavibhaga.EkaDasaAtvaYogavibhaga)
    val registry = SutraRegistry(cataloguedSutras + vartikas + yogavibhagas)
    val executableSutras: List<DerivationSutra> = registry.sutras.filterIsInstance<DerivationSutra>()
    private val executableSutrasByStage: Map<SutraStage, List<DerivationSutra>> =
        executableSutras.groupBy(DerivationSutra::stage)

    /** Canonical executable views, derived from grammatical metadata. */
    val sandhiSutras: List<DerivationSutra> = executableSutrasFor(SutraStage.sandhiPhases)
    val sankhyaSutras: List<DerivationSutra> = executableSutrasFor(
        listOf(SutraStage.PRATYAYA_SELECTION, SutraStage.ANGAKARYA, SutraStage.PADA_FORMATION) + SutraStage.sandhiPhases,
    )
    val puranaSankhyaSutras: List<DerivationSutra> = executableSutrasFor(
        SutraStage.PRATYAYA_SELECTION,
        SutraStage.ANGAKARYA,
        SutraStage.PADA_FORMATION,
        SutraStage.THUK_PHONOLOGY,
    )
    val striPratyayaSutras: List<DerivationSutra> =
        // 4.1.77–4.1.81 are feminine too, but stand after 4.1.76 तद्धिताः, which 4.1.3 does not govern here.
        executableSutrasUnder("4.1.3") + executableSutras.filter { (it as? Sutra<*, *>)?.let { s -> s.krama in 410077..410081 || s.number == "7.1.96" } == true } // 7.1.96 goes before 4.1.5: क्रोष्ट्री
    val samasaSutras: List<DerivationSutra> =
        executableSutras.filter { (it as? Sutra<*, *>)?.let { s -> s.chapter == 2 && s.pada in 1..2 } == true }

    /**
     * Kotlin rules that can execute in the shared runtime through matches/apply.
     */
    val runtimeSutras: List<Sutra<*, *>> = registry.sutras.filter {
        it is DerivationSutra
    }

    /** Canonical compatibility view; owned extensions remain in executableSutras. */
    val kriyavatSutras: List<Sutra<*, *>> = cataloguedSutras.filter { it is DerivationSutra }
    /** Worked out on first use: only tests and reports read it, and validating the whole catalogue slowed every start. */
    val catalogIssues: List<SutraCatalogIssue> by lazy {
        SutraCatalogValidator.validate(registry) + AshtadhyayiSutraValidator.validate(cataloguedSutras)
    }
    val patha = SutraPatha(cataloguedSutras)
    val pathitaCount: Int get() = patha.pathitaCount
    val kriyavatCount: Int get() = patha.kriyavatCount
    val remainingCount: Int get() = expectedSutraCount - pathitaCount

    val adhikaraSutras: List<Sutra<*, *>> by lazy {
        registry.sutras.filter { it.role is SutraRole.Adhikara }
    }
    val paribhasaSutras: List<Sutra<*, *>> by lazy {
        registry.sutras.filter { it.role is SutraRole.Paribhasha }
    }

    /** Resolves an implemented sūtra associated with a Gaṇapāṭha entry. */
    fun sutraFor(gana: Gana): Sutra<*, *> = registry.require(gana.sutra)

    fun executableSutrasUnder(adhikaraNumber: String): List<DerivationSutra> =
        registry.governedBy(adhikaraNumber).filterIsInstance<DerivationSutra>()

    fun executableSutrasAt(stage: SutraStage): List<DerivationSutra> =
        executableSutrasByStage[stage].orEmpty()

    fun executableSutrasFor(vararg stages: SutraStage): List<DerivationSutra> =
        executableSutrasFor(stages.asList())

    fun executableSutrasFor(stages: Iterable<SutraStage>): List<DerivationSutra> {
        val included = stages.toSet()
        return executableSutras.filter { it.stage in included }
    }

    fun sankhyaSutrasAt(stage: SutraStage): List<DerivationSutra> =
        if (stage == SutraStage.IT_PROCESSING) {
            executableSutrasAt(stage).filter { sutra ->
                (sutra as? Sutra<*, *>)?.let { it.chapter == 1 && it.pada == 3 } == true
            }
        } else {
            sankhyaSutras.at(stage)
        }
    fun puranaSankhyaSutrasAt(stage: SutraStage): List<DerivationSutra> =
        if (stage == SutraStage.IT_PROCESSING) {
            executableSutrasAt(stage).filter { sutra ->
                (sutra as? Sutra<*, *>)?.let { it.chapter == 1 && it.pada == 3 } == true
            }
        } else {
            puranaSankhyaSutras.at(stage)
        }
    fun striPratyayaSutrasAt(stage: SutraStage): List<DerivationSutra> =
        when (stage) {
            SutraStage.PRATYAYA_SELECTION -> striPratyayaSutras.at(stage)
            SutraStage.IT_PROCESSING -> executableSutrasAt(stage).filter { sutra ->
                // 7.1.2 makes आयन of the फ of ष्फ: गार्ग्यायणी.
                (sutra as? Sutra<*, *>)?.let { it.chapter == 1 && it.pada == 3 || it.number == "7.1.2" } == true
            }
            else -> executableSutrasAt(stage)
        }

    fun requireExecutable(number: String): DerivationSutra =
        registry.require(number) as? DerivationSutra
            ?: error("Sūtra $number is not executable.")

    private fun List<DerivationSutra>.at(stage: SutraStage): List<DerivationSutra> =
        filter { it.stage == stage }
}
