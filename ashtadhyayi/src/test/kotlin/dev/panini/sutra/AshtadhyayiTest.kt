package dev.panini.sutra

import dev.panini.ashtadhyayi.Ashtadhyayi
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AshtadhyayiTest {

    @Test
    fun `catalog and executable sutra identities are unique`() {
        val catalogNumbers = Ashtadhyayi.cataloguedSutras.map { it.sutra }
        val executableNumbers = Ashtadhyayi.executableSutras.map { it.sutra }

        assertEquals(catalogNumbers.size, catalogNumbers.distinct().size, "Duplicate catalogued sūtra number")
        assertEquals(executableNumbers.size, executableNumbers.distinct().size, "Duplicate executable sūtra number")
    }

    @Test
    fun `stage views contain only explicitly classified rules in canonical order`() {
        SutraStage.entries.filterNot { it == SutraStage.UNSPECIFIED }.forEach { stage ->
            val staged = Ashtadhyayi.executableSutrasAt(stage)

            assertTrue(staged.all { it.stage == stage }, "Incorrect rule returned for $stage")
            assertTrue(staged.none { it.stage == SutraStage.UNSPECIFIED }, "Unclassified rule returned for $stage")
            assertEquals(staged.sortedBy { it.krama }, staged, "$stage is not in canonical order")
        }
    }

    @Test
    fun `metadata routed derivation stages remain populated`() {
        val requiredStages = setOf(
            SutraStage.PRATYAYA_SELECTION,
            SutraStage.ANGAKARYA,
            SutraStage.PADA_FORMATION,
            SutraStage.THUK_PHONOLOGY,
        ) + SutraStage.sandhiPhases.filterNot { it == SutraStage.SANDHI }

        requiredStages.forEach { stage ->
            val sutras = Ashtadhyayi.executableSutrasAt(stage)
            assertTrue(sutras.isNotEmpty(), "No executable sūtras registered for $stage")
            sutras.forEach { sutra ->
                assertTrue(sutra.role !is SutraRole.Adhikara, "${sutra.sutra} routes an adhikāra as an operation")
            }
        }
    }

    @Test
    fun `sandhi phase order follows grammatical dependencies`() {
        assertEquals(
            listOf(
                SutraStage.VOWEL_SANDHI,
                SutraStage.RUTVA,
                SutraStage.POST_RUTVA,
                SutraStage.FINAL_CONSONANT_SANDHI,
                SutraStage.VISARJANIYA,
                SutraStage.SIBILANT_SANDHI,
                SutraStage.THUK_PHONOLOGY,
                SutraStage.SANDHI,
            ),
            SutraStage.sandhiPhases,
        )
    }

    @Test
    fun `owns canonical executable views for derivation domains`() {
        assertTrue(Ashtadhyayi.sandhiSutras.isNotEmpty())
        assertTrue(Ashtadhyayi.sandhiSutras.all { it.stage in SutraStage.sandhiPhases })

        assertTrue(Ashtadhyayi.sankhyaSutras.any { it.sutra == "6.3.47" })
        assertTrue(Ashtadhyayi.puranaSankhyaSutras.any { it.sutra == "5.2.48" })
        assertTrue(Ashtadhyayi.executableSutras.any { it.sutra == "7.2.35" })
        assertTrue(
            Ashtadhyayi.striPratyayaSutras.map { it.sutra }
                .containsAll(listOf("4.1.4", "4.1.5", "4.1.41", "4.1.73", "4.1.74")),
        )

        assertEquals(
            Ashtadhyayi.sankhyaSutras.filter { it.stage == SutraStage.ANGAKARYA },
            Ashtadhyayi.sankhyaSutrasAt(SutraStage.ANGAKARYA),
        )
        assertEquals(
            Ashtadhyayi.striPratyayaSutras.filter { it.stage == SutraStage.PRATYAYA_SELECTION },
            Ashtadhyayi.striPratyayaSutrasAt(SutraStage.PRATYAYA_SELECTION),
        )
    }

    @Test
    fun `derives executable views from adhikara metadata`() {
        val feminine = Ashtadhyayi.executableSutrasUnder("4.1.3").map { it.sutra }

        assertTrue("4.1.3" in feminine)
        assertTrue("4.1.41" in feminine)
        assertTrue("4.1.73" in feminine)
        assertTrue("4.1.76" !in feminine)
    }

    @Test
    fun `exposes executable derivation sutras by sutra number`() {
        val sutra = Ashtadhyayi.registry.require("6.1.101")

        assertEquals("अकः सवर्णे दीर्घः", sutra.sutraText)
        assertEquals("6.1.101", sutra.sutra)
    }


}
