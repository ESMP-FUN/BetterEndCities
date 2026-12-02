package com.esmpfun.betterend.gui.dialog

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ParagraphsTest {

    @Test
    fun `hand-wrapped lines join, blank lines and list items stay apart`() {
        val lines = listOf(
            "The elytra item frame becomes renewable: a player",
            "punches it, gets an elytra in their",
            "inventory, and the frame stays.",
            "On = every player can earn one.",
            "",
            "- Every player earns their own",
            "elytra from each ship.",
            "- Structures are protected.",
            "{cities} • Elytra: Once per ship",
            "A claim currently costs 4 x shulker shell.",
        )
        assertEquals(
            listOf(listOf(0, 1, 2), listOf(3), listOf(4), listOf(5, 6), listOf(7), listOf(8), listOf(9)),
            BeDialogs.paragraphs(lines),
        )
    }
}
