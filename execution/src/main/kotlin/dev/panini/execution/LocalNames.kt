package dev.panini.execution

import dev.panini.vyakaranam.parser.PaniniParser

/** What may be named at a place in a script: the inputs of the procedure around it, and the fields of declared records. */
data class LocalNames(val parameters: List<PrakriyaParameter>, val fields: List<Field>) {
    data class Field(val name: String, val schema: String)

    companion object {
        /** Reads only the finished sentences before [offset], so it works while the sentence at [offset] is being typed. */
        fun at(source: String, offset: Int): LocalNames {
            val before = source.substring(0, offset.coerceIn(0, source.length)).lines()
                .joinToString("\n") { it.substringBefore('#').padEnd(it.length) }
            val finished = before.substring(0, before.lastIndexOfAny(charArrayOf('।', '॥')) + 1)
            // ॥ closes a procedure, so one is still open only when a । follows the last ॥.
            val body = finished.substring(finished.lastIndexOf('॥') + 1)
            val fields = statements(finished).filterIsInstance<PvmScriptStatement.Sentence>().flatMap { sentence ->
                val schema = runCatching { TaddhitaStructEngine.detectResultSchema(sentence.text, sentence.ukti) }.getOrNull()
                schema?.fields.orEmpty().map { Field(it, schema!!.nameStem) }
            }.distinct()
            val procedure = statements(body).filterIsInstance<PvmScriptStatement.PrakriyaDefinition>().lastOrNull()
            return LocalNames(procedure?.body.orEmpty().mapNotNull(PrakriyaSignatureDeclarationParser::parameter), fields)
        }

        /** The last sentence is closed with ॥, so an unfinished procedure reads as a whole one. */
        private fun statements(text: String): List<PvmScriptStatement> {
            val trimmed = text.trimEnd()
            if (trimmed.isEmpty()) return emptyList()
            return listOf(trimmed.dropLast(1) + "॥", trimmed).firstNotNullOfOrNull { candidate ->
                runCatching { PvmScript.fromDocument(PaniniParser().parseDocument(candidate)) }.getOrNull()
            }.orEmpty()
        }
    }
}
