package dev.panini.compiler

import dev.panini.execution.PvmScript
import dev.panini.execution.PvmScriptStatement
import dev.panini.execution.PuranaPratyayaResolver
import dev.panini.execution.PrakriyaParameter
import dev.panini.execution.PrakriyaSignature
import dev.panini.execution.PrakriyaSignatureCompiler
import dev.panini.execution.PrakriyaValueType
import dev.panini.execution.TaddhitaInheritanceEngine
import dev.panini.execution.TaddhitaStructEngine
import java.io.File
import java.util.Base64

private data class ImportedProcedureContract(
    val domain: String?,
    val symbol: String,
    val parameters: List<PrakriyaParameter>,
    val precedence: dev.panini.vyakaranam.ast.PrakriyaPrecedence,
)

private fun requireConsistentSchemas(declarations: List<Pair<String, List<String>>>) {
    declarations.forEach { (name, fields) -> dev.panini.execution.TaddhitaStructSchema(name, fields) }
    declarations.groupBy({ it.first }, { it.second }).forEach { (name, definitions) ->
        require(definitions.distinct().size == 1) {
            "Conflicting Panini schema '$name': ${definitions.distinct()}."
        }
    }
}

private fun requireConsistentInheritance(declarations: List<Pair<String, String>>) {
    val registry = dev.panini.execution.PrakriyaRegistry()
    declarations.forEach { (child, parent) ->
        registry.registerInheritance(dev.panini.execution.InheritanceRelation(child, parent))
    }
}

data class PaniniModuleSource(
    val name: String,
    val content: String,
    val isEntryPoint: Boolean = true,
)

data class PaniniModuleDescriptor(
    val name: String,
    val sources: List<PaniniModuleSource>,
    val dependencies: List<PaniniModuleMetadata> = emptyList(),
) {
    init {
        require(name.isNotBlank()) { "Panini module name must not be blank." }
        require(sources.isNotEmpty()) { "A Panini module must contain source files." }
        require(sources.map(PaniniModuleSource::name).distinct().size == sources.size) {
            "Panini module source names must be unique."
        }
        require(dependencies.map(PaniniModuleMetadata::moduleName).distinct().size == dependencies.size) {
            "Panini module dependencies must have unique module names."
        }
        requireConsistentSchemas(dependencies.flatMap { it.schemas.toList() })
        requireConsistentInheritance(dependencies.flatMap { it.inheritance.toList() })
        dependencies.flatMap { dependency -> dependency.procedures.map {
            ImportedProcedureContract(it.domain, it.symbol, it.parameters, it.precedence) to dependency.moduleName
        } }
            .groupBy { it.first }.entries.firstOrNull { entry ->
                entry.value.map { it.second }.distinct().size > 1
            }?.let { ambiguous ->
                error("Ambiguous imported Panini symbol '${ambiguous.key.symbol}' in domain '${ambiguous.key.domain.orEmpty()}' from ${ambiguous.value.map { it.second }.distinct()}.")
            }
    }

    companion object {
        /** Discovers a module, optionally honoring a `panini.module` descriptor. */
        fun discover(sourceDir: File, dependencies: List<PaniniModuleMetadata> = emptyList()): PaniniModuleDescriptor {
            require(sourceDir.isDirectory) { "Panini module directory not found: ${sourceDir.absolutePath}" }
            val config = File(sourceDir, "panini.module").takeIf(File::isFile)
                ?.readLines()?.mapNotNull { line ->
                    line.substringBefore('#').trim().takeIf(String::isNotEmpty)?.let { entry ->
                        entry.substringBefore('=').trim() to entry.substringAfter('=', "").trim()
                    }
                }?.toMap().orEmpty()
            val allFiles = sourceDir.walkTopDown().filter { it.isFile && it.extension == "pvm" }
                .sortedBy { it.relativeTo(sourceDir).invariantSeparatorsPath }.toList()
            val selected = config["sources"]?.split(',')?.map(String::trim)?.filter(String::isNotEmpty)
                ?.map { File(sourceDir, it) } ?: allFiles
            val configuredEntries = config["entries"]?.split(',')?.map(String::trim)?.filter(String::isNotEmpty)?.toSet()
            val inferredEntries = allFiles.filter { file ->
                file.nameWithoutExtension.contains("mukhya", ignoreCase = true) ||
                    !file.nameWithoutExtension.endsWith("_lib") && allFiles.none {
                        it.nameWithoutExtension.contains("mukhya", ignoreCase = true)
                    }
            }.map { it.relativeTo(sourceDir).invariantSeparatorsPath }.toSet()
            val entries = configuredEntries ?: inferredEntries
            return PaniniModuleDescriptor(
                name = config["name"].orEmpty().ifBlank { sourceDir.name },
                sources = selected.map { file ->
                    require(file.isFile && file.extension == "pvm") { "Invalid Panini source: ${file.path}" }
                    val relative = file.relativeTo(sourceDir).invariantSeparatorsPath
                    PaniniModuleSource(relative, file.readText(), relative in entries)
                },
                dependencies = dependencies,
            )
        }
    }
}

enum class PaniniSymbolVisibility { PUBLIC, INTERNAL }

data class PaniniExportedProcedure(
    val symbol: String,
    val methodName: String,
    val domain: String?,
    val parameters: List<PrakriyaParameter>,
    val resultType: PrakriyaValueType?,
    val resultSchema: String?,
    val precedence: dev.panini.vyakaranam.ast.PrakriyaPrecedence = dev.panini.vyakaranam.ast.PrakriyaPrecedence.DEFAULT,
) {
    init {
        PrakriyaSignature(parameters = parameters, resultType = resultType, resultSchema = resultSchema)
    }
}

data class PaniniModuleMetadata(
    val formatVersion: Int = CURRENT_FORMAT_VERSION,
    val moduleName: String,
    val className: String,
    val procedures: List<PaniniExportedProcedure>,
    val inheritance: Map<String, String> = emptyMap(),
    val schemas: Map<String, List<String>> = emptyMap(),
) {
    init {
        require(formatVersion == CURRENT_FORMAT_VERSION) {
            "Unsupported Panini module metadata version $formatVersion; expected $CURRENT_FORMAT_VERSION."
        }
        requireConsistentSchemas(schemas.toList())
        requireConsistentInheritance(inheritance.toList())
    }

    companion object { const val CURRENT_FORMAT_VERSION = 3 }
}

object PaniniModuleMetadataCodec {
    fun encode(metadata: PaniniModuleMetadata): String = buildString {
        appendLine("format=${metadata.formatVersion}")
        appendLine("module=${encoded(metadata.moduleName)}")
        appendLine("class=${encoded(metadata.className)}")
        metadata.procedures.sortedBy(PaniniExportedProcedure::symbol).forEach { procedure ->
            val parameters = procedure.parameters.joinToString(",") {
                "${encoded(it.nameStem)}:${it.type.name}:${it.participantOrdinal ?: ""}${it.schema?.let { name -> ":" + encoded(name) }.orEmpty()}"
            }
            appendLine(listOf(
                "procedure", encoded(procedure.symbol), encoded(procedure.methodName),
                encoded(procedure.domain.orEmpty()), parameters,
                procedure.resultType?.name.orEmpty(), encoded(procedure.resultSchema.orEmpty()),
                procedure.precedence.name,
            ).joinToString("|"))
        }
        metadata.inheritance.toSortedMap().forEach { (child, parent) ->
            appendLine("inheritance|${encoded(child)}|${encoded(parent)}")
        }
        metadata.schemas.toSortedMap().forEach { (name, fields) ->
            appendLine("schema|${encoded(name)}|${fields.joinToString(",", transform = ::encoded)}")
        }
    }

    fun decode(source: String): PaniniModuleMetadata {
        val lines = source.lineSequence().filter(String::isNotBlank).toList()
        val format = lines.firstOrNull { it.startsWith("format=") }?.substringAfter('=')?.toInt()
            ?: error("Panini module metadata lacks a format version.")
        require(format == PaniniModuleMetadata.CURRENT_FORMAT_VERSION) {
            "Unsupported Panini module metadata version $format; regenerate metadata with this compiler."
        }
        val module = lines.firstOrNull { it.startsWith("module=") }?.substringAfter('=')?.let(::decoded)
            ?: error("Panini module metadata lacks a module name.")
        val className = lines.firstOrNull { it.startsWith("class=") }?.substringAfter('=')?.let(::decoded)
            ?: error("Panini module metadata lacks a class name.")
        val procedures = lines.filter { it.startsWith("procedure|") }.map { line ->
            val parts = line.split('|')
            val parameters = parts[4].takeIf(String::isNotEmpty)?.split(',')?.map { parameter ->
                val pair = parameter.split(':')
                require(pair.size in 3..4) { "Invalid procedure parameter metadata." }
                PrakriyaParameter(decoded(pair[0]), PrakriyaValueType.valueOf(pair[1]),
                    pair[2].takeIf(String::isNotEmpty)?.toLong(), schema = pair.getOrNull(3)?.let(::decoded))
            }.orEmpty()
            PaniniExportedProcedure(
                decoded(parts[1]), decoded(parts[2]), decoded(parts[3]).ifBlank { null }, parameters,
                parts[5].takeIf(String::isNotEmpty)?.let(PrakriyaValueType::valueOf),
                decoded(parts[6]).ifBlank { null },
                dev.panini.vyakaranam.ast.PrakriyaPrecedence.valueOf(parts[7]),
            )
        }
        val inheritanceDeclarations = lines.filter { it.startsWith("inheritance|") }.map { line ->
            val parts = line.split('|'); decoded(parts[1]) to decoded(parts[2])
        }
        requireConsistentInheritance(inheritanceDeclarations)
        val schemaDeclarations = lines.filter { it.startsWith("schema|") }.map { line ->
            val parts = line.split('|'); decoded(parts[1]) to parts[2].takeIf(String::isNotEmpty)
                ?.split(',')?.map(::decoded).orEmpty()
        }
        requireConsistentSchemas(schemaDeclarations)
        return PaniniModuleMetadata(format, module, className, procedures,
            inheritanceDeclarations.toMap(), schemaDeclarations.toMap())
    }

    fun read(file: File): PaniniModuleMetadata = decode(file.readText())
    fun write(metadata: PaniniModuleMetadata, file: File) {
        file.parentFile?.mkdirs()
        file.writeText(encode(metadata))
    }

    private fun encoded(value: String): String = Base64.getUrlEncoder().withoutPadding()
        .encodeToString(value.toByteArray(Charsets.UTF_8))
    private fun decoded(value: String): String = if (value.isEmpty()) "" else
        String(Base64.getUrlDecoder().decode(value), Charsets.UTF_8)
}

internal data class AnalyzedProcedure(
    val source: PaniniModuleSource,
    val definition: PvmScriptStatement.PrakriyaDefinition,
    val symbol: String,
    val localSymbol: String,
    val domain: String?,
    val signature: PrakriyaSignature,
    val visibility: PaniniSymbolVisibility,
    val methodName: String,
)

internal data class AnalyzedPaniniModule(
    val descriptor: PaniniModuleDescriptor,
    val statements: Map<PaniniModuleSource, List<PvmScriptStatement>>,
    val procedures: List<AnalyzedProcedure>,
    val inheritance: Map<String, String>,
    val schemas: Map<String, List<String>>,
)

internal object PaniniModuleAnalyzer {
    fun analyze(module: PaniniModuleDescriptor,
        parseSource: (String) -> List<PvmScriptStatement> = PvmScript::parse): AnalyzedPaniniModule {
        // An import the module has no file for may come from the standard library, compiled in as a library file.
        val library = module.sources.flatMap { dev.panini.execution.Imports.all(it.content) }.map { it.file }.distinct()
            .filter { stem -> module.sources.none { dev.panini.execution.Imports.names(stem, it.name.substringAfterLast('/').removeSuffix(".pvm")) } }
            .mapNotNull { stem -> dev.panini.execution.StandardLibrary.file(stem)?.let { file ->
                PaniniModuleSource(dev.panini.execution.StandardLibrary.PREFIX + file.name, file.readText(), isEntryPoint = false) } }
        val descriptor = if (library.isEmpty()) module else module.copy(sources = module.sources + library)
        val parsed = descriptor.sources.associateWith { parseSource(it.content) }.toMutableMap()
        val brought = mutableMapOf<PaniniModuleSource, List<PvmScriptStatement>>()
        // An import names another file of the module and procedures it declares.
        descriptor.sources.forEach { source ->
            dev.panini.execution.Imports.all(source.content).forEach { import ->
                val from = descriptor.sources.firstOrNull { it !== source &&
                    dev.panini.execution.Imports.names(import.file, it.name.substringAfterLast('/').removeSuffix(".pvm")) }
                    ?: throw dev.panini.execution.PvmSemanticException(dev.panini.execution.Imports.failure(import,
                        "No file ${import.file} is in the module."))
                val declared = parsed.getValue(from).filterIsInstance<PvmScriptStatement.PrakriyaDefinition>()
                    .mapTo(mutableSetOf()) { it.prakriya.nameIdentity.substringBefore("+").trim() }
                import.procedures.filter { it !in declared }.takeIf { it.isNotEmpty() }?.let { values ->
                    val setting = dev.panini.execution.SharedValues.bring(parsed.getValue(from), values, from.name) {
                        throw dev.panini.execution.PvmSemanticException(dev.panini.execution.Imports.failure(import, it)) }
                    if (source.isEntryPoint) brought.merge(source, setting) { held, new -> held + new.filter { it !in held } }
                }
            }
        }
        // What the program brings is set before its own first sentence.
        brought.forEach { (source, setting) -> parsed[source] = setting + parsed.getValue(source) }
        // A compound may name procedures of the module's other files.
        val projectNames = parsed.values.flatten().filterIsInstance<PvmScriptStatement.PrakriyaDefinition>()
            .mapTo(mutableSetOf()) { it.prakriya.nameIdentity.substringBefore("+").trim() }
        val statements = if (descriptor.sources.size < 2) parsed
            else parsed.mapValues { (_, unit) -> dev.panini.execution.Composition.lower(unit, projectNames) }
        val knownOperationStems = statements.values.flatten()
            .filterIsInstance<PvmScriptStatement.PrakriyaDefinition>()
            .mapTo(mutableSetOf()) { it.prakriya.nameIdentity }
        descriptor.dependencies.flatMap { it.procedures }.forEach { knownOperationStems.add(it.symbol) }
        val procedures = statements.flatMap { (source, unitStatements) ->
            var activeDomain: String? = null
            unitStatements.mapNotNull { statement ->
                if (statement is PvmScriptStatement.AdhikaraDefinition) {
                    activeDomain = statement.scope.domainIdentity
                    return@mapNotNull null
                }
                val definition = statement as? PvmScriptStatement.PrakriyaDefinition ?: return@mapNotNull null
                val symbol = definition.prakriya.nameIdentity
                val domain = definition.prakriya.domainIdentity ?: activeDomain
                val signature = inferSignature(definition, knownOperationStems)
                AnalyzedProcedure(
                    source, definition, symbol, symbol, domain,
                    signature,
                    if (definition.isInternal) PaniniSymbolVisibility.INTERNAL else PaniniSymbolVisibility.PUBLIC,
                    "prakriya_${stableMethodSuffix(source.name, domain, symbol, signature, definition)}",
                )
            }
        }
        procedures.groupBy {
            listOf(
                it.domain.orEmpty(), it.localSymbol, signatureKey(it.signature),
                it.definition.prakriya.modifiers.toString(),
            )
        }
            .entries.firstOrNull { it.value.size > 1 }?.let { duplicate ->
                error("Duplicate Panini procedure '${duplicate.value.first().localSymbol}' in domain '${duplicate.value.first().domain.orEmpty()}'.")
            }
        val inheritanceDeclarations = statements.values.flatten().filterIsInstance<PvmScriptStatement.AdhikaraDefinition>()
            .mapNotNull { TaddhitaInheritanceEngine.detectInheritanceAdhikara(it.scope.domain) }
            .map { it.childStem to it.parentStem }
        requireConsistentInheritance(descriptor.dependencies.flatMap { it.inheritance.toList() } + inheritanceDeclarations)
        val inheritance = inheritanceDeclarations.toMap()
        val schemaDeclarations = statements.values.flatten().filterIsInstance<PvmScriptStatement.Sentence>()
            .mapNotNull { TaddhitaStructEngine.detectResultSchema(it.text, it.ukti) }
            .map { it.nameStem to it.fields }
        requireConsistentSchemas(descriptor.dependencies.flatMap { it.schemas.toList() } + schemaDeclarations)
        val schemas = schemaDeclarations.toMap()
        return AnalyzedPaniniModule(descriptor, statements, procedures, inheritance, schemas)
    }

    private fun inferSignature(definition: PvmScriptStatement.PrakriyaDefinition,
        knownOperationStems: Set<String>): PrakriyaSignature {
        val declared = PrakriyaSignatureCompiler.compile(definition.body, definition.prakriya.declaredResult,
            definition.prakriya.resultPredicate)
        if (declared.parameters.isNotEmpty()) return declared
        val ordinalParameters = PrakriyaSignatureCompiler.positionalParameters(
            definition.body, declared.argumentType, knownOperationStems)
        return declared.copy(parameters = ordinalParameters)
    }

    private fun signatureKey(signature: PrakriyaSignature): String = signature.parameters.joinToString {
        "${it.type.name}:${it.participantOrdinal ?: ""}"
    }
    private fun stableMethodSuffix(
        source: String,
        domain: String?,
        symbol: String,
        signature: PrakriyaSignature,
        definition: PvmScriptStatement.PrakriyaDefinition,
    ): String = (listOf(
        source, domain.orEmpty(), symbol, signatureKey(signature), definition.prakriya.modifiers.toString(),
    ).joinToString("\u0000")).hashCode().toUInt().toString(16)
}
