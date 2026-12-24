package dev.panini.execution

import dev.panini.execution.sutra.ProgramSutraArthaCodec
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.math.BigInteger
import kotlin.test.Test
import kotlin.test.assertEquals

class LargeNumberCodecTest {
    @Test fun `a number past the range of Long is kept exactly`() {
        val value = SanskritValue.MahaSankhya(BigInteger.TEN.pow(40) + BigInteger.ONE)
        val bytes = ByteArrayOutputStream().also { PersistedSanskritValueCodec.write(DataOutputStream(it), value) }.toByteArray()
        assertEquals(value, PersistedSanskritValueCodec.read(DataInputStream(ByteArrayInputStream(bytes))))
        assertEquals(value, ProgramSutraArthaCodec.decodeValue(ProgramSutraArthaCodec.encodeValue(value)))
    }
}
