package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.GANDHANA

/** 1.3.32 गन्धनावक्षेपणसेवनसाहसिक्यप्रतियत्नप्रकथनोपयोगेषु कृञः: उत्कुरुते, श्येनो वर्तिकामुदाकुरुते, गणकानुपकुरुते. */
object GandhanavakshepanasevanasahasikyapratiyatnaprakathanopayogeshuKrnahSutra : PadaSutra("1.3.32", "गन्धनावक्षेपणसेवनसाहसिक्यप्रतियत्नप्रकथनोपयोगेषु कृञः",
    "गन्धन, अवक्षेपण, सेवन, साहसिक्य, प्रतियत्न, प्रकथन और उपयोग में कृ से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("08.0010") && c.says(GANDHANA) }
}
