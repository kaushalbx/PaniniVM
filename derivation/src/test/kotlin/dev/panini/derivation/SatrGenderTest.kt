package dev.panini.derivation

import dev.panini.core.*
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** The feminine and neuter of शतृ (7.1.78–7.1.81, 4.1.6), with the Kāśikā's examples. */
class SatrGenderTest {
    private fun made(root: String, nic: Boolean = false) = KrdantaEngine().deriveSourceStem(root, "शतृँ", sanadiPratyayas = if (nic) listOf("णिच्") else emptyList()) as KrdantaSourceStem.Productive

    private fun feminine(root: String, nic: Boolean = false): Set<String> = made(root, nic).let { stem ->
        StriPratyayaEngine().deriveAll(StriPratyayaRequest(stem.surface, Samjna.NIP, setOf(ItMarker.U), stem.satrMaking, stem.satrRoot)).map { it.final.surface }.toSet()
    }

    private fun neuter(root: String, vacana: Vacana): Set<String> = made(root).let { stem ->
        SubantaEngine().deriveAll(SubantaDerivationRequest(stem.surface, Vibhakti.PRATHAMA, vacana, Linga.NAPUMSAKA, sourceSuffixUpadeshas = stem.satrMaking, sourceDhatuId = stem.satrRoot))
            .filter { r -> r.applications.none { it.sutra in setOf("8.4.46", "8.4.47", "8.4.56", "8.4.57") } }.map { it.final.surface }.toSet()
    }

    @Test fun `num always after sap and syan (7_1_81)`() {
        for ((root, form) in listOf("01.0001" to "भवन्ती", "01.1151" to "पचन्ती", "04.0001" to "दीव्यन्ती", "10.0001" to "चोरयन्ती")) {
            assertEquals(setOf(form), feminine(root), root); assertEquals(setOf(form), neuter(root, Vacana.DVIVACANA), root)
        }
        assertEquals(setOf("कारयन्ती"), feminine("08.0010", nic = true)); assertEquals(setOf("दापयन्ती"), feminine("03.0010", nic = true))
    }

    @Test fun `num by option after another a (7_1_80)`() {
        for ((root, forms) in listOf("06.0001" to setOf("तुदन्ती", "तुदती"), "02.0044" to setOf("यान्ती", "याती"))) {
            assertEquals(forms, feminine(root), root); assertEquals(forms, neuter(root, Vacana.DVIVACANA), root)
        }
    }

    @Test fun `no num elsewhere`() {
        for ((root, form) in listOf("08.0010" to "कुर्वती", "05.0001" to "सुन्वती", "02.0001" to "अदती", "02.0002" to "घ्नती", "01.1092" to "शृण्वती", "09.0001" to "क्रीणती", "02.0060" to "सती", "03.0010" to "ददती", "02.0067" to "जाग्रती"))
            assertEquals(setOf(form), feminine(root), root)
    }

    @Test fun `neuters (7_1_72, 7_1_79)`() {
        assertEquals(setOf("भवद्"), neuter("01.0001", Vacana.EKAVACANA)); assertEquals(setOf("भवन्ति"), neuter("01.0001", Vacana.BAHUVACANA))
        assertEquals(setOf("कुर्वन्ति"), neuter("08.0010", Vacana.BAHUVACANA))
        assertEquals(setOf("ददन्ति", "ददति"), neuter("03.0010", Vacana.BAHUVACANA)); assertEquals(setOf("जाग्रन्ति", "जाग्रति"), neuter("02.0067", Vacana.BAHUVACANA))
    }
}
