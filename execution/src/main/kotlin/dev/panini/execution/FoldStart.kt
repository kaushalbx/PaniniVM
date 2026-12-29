package dev.panini.execution

import dev.panini.core.KrtAffix
import dev.panini.vyakaranam.ast.*

/**
 * The first value of a fold, said with आरभ्य: `शून्य + ङसिँ आङ् + रभँ + ल्यप् सूची + अम् योग + टा सम् + क्षिपँ + लोट् + सिप्`
 * (शून्याद् आरभ्य सूचीं योगेन सङ्क्षिप). What one begins from is in the ablative: कार्त्तिक्याः प्रभृति इति भाष्यप्रयोगात् प्रभृत्यर्थयोगे पञ्चमी, "भवात् प्रभृति आरभ्य वा
 * सेव्यो हरिः" (Siddhāntakaumudī on 2.3.29). आरभ्य is no action of its own here. The dative of older programs is still read, with a warning (§16.1).
 */
internal object FoldStart {
    private val dative = mapOf("ङसिँ" to "ङे", "भ्याम्" to "भ्याम्", "भ्यस्" to "भ्यस्")

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> = eachSentence(statements) { sentence ->
        val ukti = sentence.ukti!!
        if ("रभँ" !in sentence.text) sentence
        else Starts.transform(ukti.body).let { if (it === ukti.body) sentence else sentence.copy(ukti = ukti.copy(body = it)) }
    }

    fun isFold(verb: TingantaPada) = verb.dhatu.mulaDhatu in setOf("क्षिपँ", "क्षिप्") && verb.upasargas == listOf("सम्")

    private object Starts : ProgramNodeTransformer() {
        override fun visitInvocation(node: Invocation): ProgramNode = started(node) ?: node
    }

    private fun started(node: Invocation): ProgramNode? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        if (!isFold(sentence.tinganta)) return null
        val at = sentence.padas.indexOfFirst { pada -> ((pada as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.let {
            it.krtAffix == KrtAffix.LYAP && it.dhatu.mulaDhatu in setOf("रभँ", "रभ्") && it.dhatu.sanadiPratyayas.isEmpty() && it.upasargas == listOf("आङ्") } == true }
        val from = sentence.padas.getOrNull(at - 1) as? SubantaPada ?: return null
        val sup = dative[from.sup.text] ?: return null
        val first = from.copy(sup = SupPratyaya(sup, sup)).inheritLocation(from)
        return node.withPadas(sentence.padas.take(at - 1) + first + sentence.padas.drop(at + 1), sentence.tinganta)
    }
}
