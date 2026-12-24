package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals

/** 3.3.126 ईषद्दुःसुषु … खल्: with ईषत्, and with सु or दुस् outside an inner upasarga (Kāśikā: ईषत्करः, सुप्रलम्भः). */
class KhalUpapadaTest {
    private fun stem(root: String, upasargas: List<String> = emptyList(), upapada: String? = null) =
        (KrdantaEngine().deriveSourceStem(root, "खल्", upasargas = upasargas, upapada = upapada) as KrdantaSourceStem.Productive).surface

    @Test fun `ईषत् makes an upapada compound with the खल् word`() {
        assertEquals("ईषत्कर", stem("08.0010", upapada = "ईषत्"))
        assertEquals("ईषल्लभ", stem("01.1130", upapada = "ईषत्"))
    }

    @Test fun `सु or दुस् outside प्र still licenses खल्, and प्र gives नुम् (7_1_67)`() {
        assertEquals("सुप्रलम्भ", stem("01.1130", listOf("सु", "प्र")))
        assertEquals("दुष्प्रलम्भ", stem("01.1130", listOf("दुस्", "प्र")))
    }
}
