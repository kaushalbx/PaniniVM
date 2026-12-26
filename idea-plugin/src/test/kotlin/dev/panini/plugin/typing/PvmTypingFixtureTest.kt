package dev.panini.plugin.typing

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import dev.panini.plugin.PvmFileType
import dev.panini.plugin.settings.PvmSettings

class PvmTypingFixtureTest : BasePlatformTestCase() {
    override fun setUp() { super.setUp(); PvmSettings.current().romanTyping = true }
    override fun tearDown() { try { PvmSettings.current().romanTyping = false } finally { super.tearDown() } }

    private fun typed(before: String, keys: String): String {
        myFixture.configureByText(PvmFileType.INSTANCE, "$before<caret>")
        myFixture.type(keys)
        return myFixture.editor.document.text
    }

    fun testRomanLettersBecomeDevanagariAsTheyAreTyped() {
        assertEquals("राम + सुँ ।", typed("", "rAma + su~ |"))
        assertEquals("फल + अम् ॥", typed("", "phala + am ||"))
        assertEquals("म्", typed("", "m"))
        assertEquals("मा", typed("म्", "A"))
    }

    fun testCommentsAndTheOffSwitchKeepRomanLetters() {
        assertEquals("# rAma", typed("# ", "rAma"))
        PvmSettings.current().romanTyping = false
        assertEquals("rAma", typed("", "rAma"))
    }
}
