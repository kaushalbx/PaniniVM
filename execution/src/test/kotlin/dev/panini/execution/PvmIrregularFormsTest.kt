package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

/** Irregular nouns and pronouns written in PVM come out in their taught forms, alone and in a sentence. */
class PvmIrregularFormsTest {
    private fun said(source: String) = PvmUktiSadhaka().certify("$source ।").joinToString(" ") { it.surface }

    @Test fun `irregular words have their taught forms`() {
        val expected = mapOf(
            "तद् + भिस्" to "तैः", "किम् + भिस्" to "कैः", "यद् + भिस्" to "यैः", "एतद् + भिस्" to "एतैः", "इदम् + भिस्" to "एभिः", "अदस् + भिस्" to "अमीभिः",
            "अदस् + टा" to "अमुना", "अस्मद् + सुँ" to "अहम्", "अस्मद् + औ" to "आवाम्", "अस्मद् + जस्" to "वयम्", "अस्मद् + अम्" to "माम्", "अस्मद् + शस्" to "अस्मान्",
            "अस्मद् + टा" to "मया", "अस्मद् + ङे" to "मह्यम्", "अस्मद् + ङस्" to "मम", "अस्मद् + आम्" to "अस्माकम्", "अस्मद् + ङि" to "मयि",
            "युष्मद् + टा" to "त्वया", "युष्मद् + ङे" to "तुभ्यम्", "युष्मद् + ङस्" to "तव", "युष्मद् + आम्" to "युष्माकम्",
            "सखि + सुँ" to "सखा", "सखि + टा" to "सख्या", "पथिन् + सुँ" to "पन्थाः", "पथिन् + टा" to "पथा", "युवन् + टा" to "यूना", "श्वन् + टा" to "शुना",
            "विद्वस् + टा" to "विदुषा", "राजन् + टा" to "राज्ञा", "गो + शस्" to "गाः", "दधि + टा" to "दध्ना", "श्री + ङे" to "श्रियै", "स्त्री + जस्" to "स्त्रियः", "नदी + ङे" to "नद्यै",
            "रम + टाप् + ङे" to "रमायै", "माला + ङे" to "मालायै", "पति + जस्" to "पतयः", "पति + ङि" to "पत्यौ")
        assertEquals(expected, expected.keys.associateWith { runCatching { said(it) }.getOrElse { e -> "${e.message}" } })
    }

    @Test fun `a sentence with a pronoun is right`() {
        assertEquals("रामः मह्यम् फलम् ददाति", said("राम + सुँ अस्मद् + ङे फल + अम् डुदाञ् + लट् + तिप्"))
    }
}
