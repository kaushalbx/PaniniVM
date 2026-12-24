package dev.panini.execution

import java.io.DataInputStream
import java.io.DataOutputStream

/** Binary value codec shared by V2 conversation state and kriyā memory. */
internal object PersistedSanskritValueCodec {
    fun write(output: DataOutputStream, value: SanskritValue) {
        with(output) {
            when (value) {
                is SanskritValue.Purana -> { writeByte(11); writeLong(value.value); writeUTF(value.word) }
                is SanskritValue.Sankhya -> { writeByte(1); writeLong(value.value); writeUTF(value.word) }
                is SanskritValue.MahaSankhya -> { writeByte(12); writeUTF(value.value.toString()) }
                is SanskritValue.Rational -> if (value.isSmall) {
                    writeByte(2); writeLong(value.numerator.toLong()); writeLong(value.denominator.toLong()); writeUTF(value.word)
                } else {
                    writeByte(13); writeUTF(value.numerator.toString()); writeUTF(value.denominator.toString()); writeUTF(value.word)
                }
                is SanskritValue.Shabda -> {
                    writeByte(3); writeUTF(value.text); writeInt(value.samjnas.size)
                    value.samjnas.forEach { writeUTF(PersistedSamjnaCodec.encode(it)) }
                }
                is SanskritValue.Gana -> {
                    writeByte(4); writeInt(value.elements.size); value.elements.forEach { write(output, it) }
                }
                is SanskritValue.Suchi -> {
                    writeByte(if (value.memberType == null) 5 else 10)
                    value.memberType?.let { writeUTF(it.name) }
                    writeInt(value.items.size); value.items.forEach { write(output, it) }
                }
                is SanskritValue.Satya -> { writeByte(6); writeBoolean(value.boolean) }
                SanskritValue.Lopa -> writeByte(7)
                is SanskritValue.Range -> {
                    writeByte(8); write(output, value.minimum); write(output, value.maximum)
                }
                is SanskritValue.Rupa -> {
                    writeByte(9); writeUTF(value.schema); writeInt(value.fields.size)
                    value.fields.forEach { (name, field) -> writeUTF(name); write(output, field) }
                }
            }
        }
    }

    fun read(input: DataInputStream): SanskritValue = with(input) {
        when (val tag = readByte().toInt()) {
            11 -> SanskritValue.Purana(readLong(), readUTF())
            1 -> SanskritValue.Sankhya(readLong(), readUTF())
            13 -> SanskritValue.Rational(java.math.BigInteger(readUTF()), java.math.BigInteger(readUTF()), readUTF())
            12 -> SanskritValue.MahaSankhya(java.math.BigInteger(readUTF()))
            2 -> SanskritValue.Rational(readLong(), readLong(), readUTF())
            3 -> SanskritValue.Shabda(
                readUTF(),
                buildSet { repeat(readCount()) { add(PersistedSamjnaCodec.decode(readUTF())) } },
            )
            4 -> SanskritValue.Gana(buildList { repeat(readCount()) { add(read(input)) } })
            5 -> SanskritValue.Suchi(buildList { repeat(readCount()) { add(read(input)) } })
            10 -> {
                val memberType = ListMemberType.valueOf(readUTF())
                SanskritValue.Suchi(buildList { repeat(readCount()) { add(read(input)) } }, memberType)
            }
            6 -> SanskritValue.Satya(readBoolean())
            7 -> SanskritValue.Lopa
            8 -> SanskritValue.Range(
                read(input) as SanskritValue.Sankhya,
                read(input) as SanskritValue.Sankhya,
            )
            9 -> SanskritValue.Rupa(
                readUTF(),
                buildMap { repeat(readCount()) {
                    val name = readUTF()
                    require(name !in this) { "Duplicate persisted record field: $name" }
                    put(name, read(input))
                } },
            )
            else -> throw IllegalArgumentException("Unknown persisted Sanskrit value type: $tag")
        }
    }

    private fun DataInputStream.readCount(): Int = readInt().also {
        require(it >= 0) { "Persisted value member count must not be negative." }
    }
}
