package dev.panini.execution

import dev.panini.execution.memory.FileKriyaMemoryStore
import dev.panini.execution.memory.KriyaMemory
import dev.panini.execution.persistence.FileStateStore
import java.io.File
import kotlin.test.*

/** A VM given no folder keeps its sessions in memory: they last as long as the VM and touch no disk. */
class InMemorySessionTest {
    private fun sessionFolders() = File(System.getProperty("java.io.tmpdir"))
        .list { _, name -> name.startsWith("paninivm_sessions_") }.orEmpty().toSet()

    @Test fun `a VM without a folder remembers across lines and writes no folder`() {
        val before = sessionFolders()
        val vm = PaniniVM()
        assertTrue(vm.eval("पञ्चन् + शस् सङ्ख्या + ङि स्था + णिच् + लोट् + सिप् ।", sessionKey = "s") is ExecutionResult.Success)
        val printed = vm.eval("सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ।", sessionKey = "s")
        assertEquals("पञ्चन्", (printed as ExecutionResult.Success).value)
        assertEquals(before, sessionFolders())
    }

    @Test fun `the in-memory state store round-trips and deletes`() {
        val store = FileStateStore(null)
        val context = SambhashanaContext(speaker = "अहम्", listener = "त्वम्", turnNumber = 3)
        store.save("k", context)
        assertEquals(listOf("k"), store.listKeys())
        assertEquals(3, store.load("k")?.turnNumber)
        assertTrue(store.delete("k"))
        assertNull(store.load("k"))
    }

    @Test fun `the in-memory kriya store keeps nothing it was not given`() {
        val store = FileKriyaMemoryStore(null)
        assertNull(store.load("k") { emptyList() })
        store.save("k", KriyaMemory())
        assertNotNull(store.load("k") { emptyList() })
        assertTrue(store.delete("k"))
        assertNull(store.load("k") { emptyList() })
    }
}
