package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.27 शृतं पाके: श्रा, also with णिच्, is शृ before क्त when milk or an oblation is cooked: शृतं क्षीरम्; elsewhere श्राणा यवागूः. */
object ShrtamPakeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.27", text = "शृतं पाके",
    hindiExplanation = "दूध या हवि के पाक में श्रा का क्त में शृत निपातित है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610027,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("8.2.43", "7.2.35"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in setOf("02.0048", "01.0922", "01.1067") }
        ?.takeIf { context.terms.last().matchesAffix(KrtAffix.KTA) }

    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.KSHIRA_HAVIS) && sutra !in context.appliedSutras && root(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(root(context)).let { root -> context.terms.firstOrNull { it.matchesAffix(SanadiAffix.NIC) }.let { nic -> if (nic == null) context else context.removeTerm(nic.id, sutra) }.replaceRootWithForm(root, "शृ", ItStatus.ANIT, sutra) }, "6.1.27 puts शृ for श्रा before क्त.")
}
