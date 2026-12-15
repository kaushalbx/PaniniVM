package dev.panini.execution.persistence

import dev.panini.execution.LegacySanskritValueCodec
import dev.panini.execution.PersistedSamjnaCodec
import dev.panini.execution.PersistedSanskritValueCodec
import dev.panini.execution.SambhashanaContext
import dev.panini.execution.SanskritValue
import dev.panini.execution.SmrtaPhala
import dev.panini.shiksha.Samjna
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.File
import java.util.Base64

/**
 * Versioned store that round-trips complete conversation state. Given a folder it keeps each session in a file there;
 * given none it keeps the context objects themselves in memory (they are immutable), for a VM whose sessions need not
 * outlive it.
 */
class FileStateStore(private val storageDir: File?) : StateStore {
    private val inMemory = java.util.concurrent.ConcurrentHashMap<String, SambhashanaContext>()

    init {
        require(storageDir == null || !storageDir.exists() || storageDir.isDirectory) { "State path is not a directory: $storageDir" }
    }

    override fun save(key: String, context: SambhashanaContext) {
        if (storageDir == null) { inMemory[key] = context; return }
        val lines = mutableListOf(StateFileSchema.HEADER_V2)
        lines += record(StateRecordType.CONTEXT, context.speaker, context.listener, context.turnNumber.toString())
        context.mentionedEntities.forEach { (name, value) ->
            lines += record(StateRecordType.ENTITY, name, value, encodeSamjnas(context.mentionedEntitySamjnas[name].orEmpty()))
        }
        context.previousResults.forEach { (name, value) ->
            lines += record(
                StateRecordType.RESULT, name, value, encodeSamjnas(context.previousResultSamjnas[name].orEmpty()),
                encodeTyped(context.previousTypedResults[name]),
            )
        }
        context.resultHistory.forEach { result ->
            lines += record(
                StateRecordType.HISTORY, result.id, result.turnNumber.toString(), result.invocationId,
                result.value, encodeSamjnas(result.samjnas), encodeTyped(result.typedValue),
            )
        }
        context.metadata.forEach { (name, value) -> lines += record(StateRecordType.META, name, value) }
        val text = lines.joinToString("\n", postfix = "\n")
        require(storageDir.isDirectory || storageDir.mkdirs()) { "Cannot create state directory: $storageDir" }
        fileFor(storageDir, key).writeText(text)
    }

    override fun load(key: String): SambhashanaContext? {
        if (storageDir == null) return inMemory[key]
        val lines = fileFor(storageDir, key).takeIf { it.exists() }?.readLines() ?: return null
        if (lines.firstOrNull() != StateFileSchema.HEADER_V2) return null

        var speaker = "प्रयोक्ता"
        var listener = "यन्त्रम्"
        var turnNumber = 0
        val entities = linkedMapOf<String, String>()
        val entitySamjnas = linkedMapOf<String, Set<Samjna>>()
        val results = linkedMapOf<String, String>()
        val resultSamjnas = linkedMapOf<String, Set<Samjna>>()
        val typedResults = linkedMapOf<String, SanskritValue>()
        val history = mutableListOf<SmrtaPhala>()
        val metadata = linkedMapOf<String, String>()

        lines.drop(1).filter(String::isNotBlank).forEach { line ->
            val fields = decodeRecord(line)
            when (StateRecordType.fromWireName(fields.firstOrNull())) {
                StateRecordType.CONTEXT -> {
                    speaker = fields[1]; listener = fields[2]; turnNumber = fields[3].toInt()
                }
                StateRecordType.ENTITY -> {
                    entities[fields[1]] = fields[2]; entitySamjnas[fields[1]] = decodeSamjnas(fields[3])
                }
                StateRecordType.RESULT -> {
                    val name = fields[1]
                    results[name] = fields[2]
                    resultSamjnas[name] = decodeSamjnas(fields[3])
                    decodeTyped(fields[4], fields[2], resultSamjnas.getValue(name))?.let { typedResults[name] = it }
                }
                StateRecordType.HISTORY -> history += SmrtaPhala(
                    id = fields[1], turnNumber = fields[2].toInt(), invocationId = fields[3],
                    value = fields[4], samjnas = decodeSamjnas(fields[5]),
                    typedValue = decodeTyped(fields[6], fields[4], decodeSamjnas(fields[5])),
                )
                StateRecordType.META -> metadata[fields[1]] = fields[2]
                null -> Unit
            }
        }
        return SambhashanaContext(
            speaker, listener, entities, entitySamjnas, results, resultSamjnas,
            typedResults, history, turnNumber, metadata,
        )
    }

    override fun delete(key: String): Boolean =
        if (storageDir == null) inMemory.remove(key) != null else fileFor(storageDir, key).let { it.exists() && it.delete() }

    override fun listKeys(): List<String> = if (storageDir == null) inMemory.keys.toList() else storageDir.listFiles { _, name -> name.endsWith(EXTENSION) }
        ?.mapNotNull { file ->
            runCatching { decode(file.name.removeSuffix(EXTENSION)) }.getOrNull()
        }.orEmpty()

    private fun fileFor(directory: File, key: String): File {
        val safe = encode(key)
        return File(directory, safe + EXTENSION)
    }

    private fun record(type: StateRecordType, vararg values: String): String =
        (listOf(type.name) + values.map(::encode)).joinToString("\t")

    private fun decodeRecord(line: String): List<String> = line.split('\t').mapIndexed { index, field ->
        if (index == 0) field else decode(field)
    }

    private fun encode(value: String): String =
        if (value.isEmpty()) "" else base64Encoder.encodeToString(value.toByteArray(Charsets.UTF_8))

    private fun decode(value: String): String =
        if (value.isEmpty()) "" else String(base64Decoder.decode(value), Charsets.UTF_8)

    private fun encodeSamjnas(values: Set<Samjna>): String =
        values.joinToString(",", transform = PersistedSamjnaCodec::encode)

    private fun decodeSamjnas(value: String): Set<Samjna> = value.split(',').filter(String::isNotEmpty)
        .mapTo(mutableSetOf(), PersistedSamjnaCodec::decode)

    private fun encodeTyped(value: SanskritValue?): String {
        if (value == null) return ""
        val bytes = ByteArrayOutputStream().also { output ->
            DataOutputStream(output).use { PersistedSanskritValueCodec.write(it, value) }
        }.toByteArray()
        return VALUE_V2_PREFIX + base64Encoder.encodeToString(bytes)
    }

    private fun decodeTyped(type: String, display: String, samjnas: Set<Samjna>): SanskritValue? = when {
        type.startsWith(VALUE_V2_PREFIX) -> runCatching {
            val bytes = base64Decoder.decode(type.removePrefix(VALUE_V2_PREFIX))
            DataInputStream(ByteArrayInputStream(bytes)).use(PersistedSanskritValueCodec::read)
        }.getOrNull()
        else -> LegacySanskritValueCodec.decode(type, display, samjnas)
    }

    private companion object {
        const val EXTENSION = ".state"
        const val VALUE_V2_PREFIX = "VALUE_V2:"
        val base64Encoder: Base64.Encoder = Base64.getUrlEncoder()
        val base64Decoder: Base64.Decoder = Base64.getUrlDecoder()
    }
}
