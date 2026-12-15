package dev.panini.vyakaranam.ast

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import kotlin.test.*

class VikaranaConstraintTest {
    @Test fun `known active causative contradictions do not claim to reject passive morphology`() {
        for (affix in Vikarana.entries) {
            val form = causative.copy(vikarana = affix)
            val contradictory = affix != Vikarana.SHAP && affix != Vikarana.YAK
            assertEquals(contradictory, form.hasContradictorySanadiVikarana())
            assertEquals(contradictory, form.copy(ting = TingPratyaya("त", "त")).hasContradictorySanadiVikarana())
        }
        assertFalse(causative.copy(vikarana = null).hasContradictorySanadiVikarana())
    }
    private val causative = TingantaPada(
        "deliberately non-semantic source text", emptyList(),
        DhatuPrakriti("ignored", "युज्", listOf("णिच्")),
        Lakara.LOT, TingPratyaya("सिप्", "सिप्"), Vikarana.SHAP,
    )

    @Test fun `constraint uses parsed morphology and only relaxes supported causative shap`() {
        assertNull(causative.lexicalGanaConstraint())
        assertNull(causative.copy(lakara = Lakara.LAT).lexicalGanaConstraint())
        assertEquals(DhatuGana.BHVADI, causative.copy(
            dhatu = causative.dhatu.copy(sanadiPratyayas = emptyList())).lexicalGanaConstraint())
        assertNull(causative.copy(lakara = Lakara.LANG).lexicalGanaConstraint())
        assertNull(causative.copy(lakara = Lakara.LING).lexicalGanaConstraint())
        assertNull(causative.copy(
            dhatu = causative.dhatu.copy(sanadiPratyayas = listOf("सन्", "णिच्"))).lexicalGanaConstraint())
        assertEquals(DhatuGana.BHVADI, causative.copy(lakara = Lakara.LIT).lexicalGanaConstraint())
        for (affix in Vikarana.entries.filter { it != Vikarana.SHAP }) {
            assertEquals(affix.gana, causative.copy(vikarana = affix).lexicalGanaConstraint(), affix.upadesha)
        }
    }

    @Test fun `every sanadi stem takes shap or yak, and lung its own aorist markers`() {
        fun form(sanadi: String, lakara: Lakara, ending: String, vikarana: Vikarana) = causative.copy(
            dhatu = DhatuPrakriti("ignored", "युज्", listOf(sanadi)), lakara = lakara, ting = TingPratyaya(ending, ending), vikarana = vikarana)
        for (sanadi in listOf("सन्", "यङ्")) {
            assertFalse(form(sanadi, Lakara.LAT, "त", Vikarana.SHAP).hasContradictorySanadiVikarana())
            assertTrue(form(sanadi, Lakara.LAT, "त", Vikarana.SHYAN).hasContradictorySanadiVikarana())
            assertFalse(form(sanadi, Lakara.LUNG, "त", Vikarana.SIC).hasContradictorySanadiVikarana())
            assertTrue(form(sanadi, Lakara.LUNG, "त", Vikarana.CHANG).hasContradictorySanadiVikarana())
        }
        assertFalse(form("णिच्", Lakara.LUNG, "तिप्", Vikarana.CHANG).hasContradictorySanadiVikarana())
        assertTrue(form("णिच्", Lakara.LUNG, "तिप्", Vikarana.SIC).hasContradictorySanadiVikarana())
        assertFalse(form("णिच्", Lakara.LUNG, "आताम्", Vikarana.SIC).hasContradictorySanadiVikarana())
        assertTrue(form("णिच्", Lakara.LRT, "तिप्", Vikarana.SHAP).hasContradictorySanadiVikarana())
    }
}
