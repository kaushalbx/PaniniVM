package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.ashtadhyayi.adhyaya8.pada4.AASutra
import dev.panini.shiksha.AbhyantaraPrayatna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import kotlin.test.Test
import kotlin.test.assertEquals

/** The spellings that 8.3.18 and 8.4.46–8.4.52 give, by the teacher the speaker follows. The examples are the Kāśikā's. */
class TeacherOpinionSandhiTest {
    private fun said(teacher: String) = setOfNotNull(teacher.takeIf(String::isNotEmpty)?.let(DerivationalEnvironment::valueOf))

    /** the stem | gender | the teacher | every spelling of its first case */
    @Test fun `doubling, by each teacher`() {
        val wrong = """
            अर्क|PUMS||अर्कः अर्क्कः
            अर्क|PUMS|SHAKALYA_MATA|अर्कः
            उष्ट्र|PUMS||उष्ट्रः उष्ष्ट्रः
            उष्ट्र|PUMS|SHAKATAYANA_MATA|उष्ट्रः
            दात्र|NAPUMSAKA||दात्रम् दात्त्रम्
            दात्र|NAPUMSAKA|ACARYA_MATA|दात्रम्
        """.trimIndent().lines().mapNotNull { row ->
            val (stem, gender, teacher, expected) = row.split("|")
            val made = SubantaEngine().deriveAll(SubantaDerivationRequest(stem, Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.valueOf(gender), environments = said(teacher)))
                .filter { r -> r.applications.none { it.sutra == "8.4.57" } }.map { it.final.surface }.toSet()
            "$row => $made".takeIf { made != expected.split(" ").toSet() }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test fun `8_3_18 keeps the light y that 8_3_19 may drop`() {
        fun pada(id: String, surface: String, source: VisargaSource? = null) =
            SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface), visargaSource = source)
        fun forms(teacher: String) = SandhiEngine().let { engine ->
            engine.joinAll(listOf(pada("l", "कः", VisargaSource.S), pada("r", "आस्ते")), environments = said(teacher)).withoutIndependentOptions().map(engine::render).toSet() }
        assertEquals(setOf("क आस्ते", "कयास्ते"), forms(""))
        assertEquals(setOf("कयास्ते"), forms("SHAKATAYANA_MATA"))
    }

    @Test fun `8_4_68 the short a is said closed`() {
        assertEquals(AbhyantaraPrayatna.SAMVRTA, AASutra.spoken("अ".toVarnas().single() as Svara))
        assertEquals(AbhyantaraPrayatna.VIVRTA, AASutra.spoken(Svara.AA))
    }
}
