package com.esmpfun.betterend.setup

import org.bukkit.configuration.file.YamlConfiguration
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import java.io.InputStreamReader
import java.nio.file.Files

class SetupCatalogPathsTest {

    private fun bundledText(name: String): String =
        javaClass.classLoader.getResourceAsStream(name)?.use { String(it.readBytes(), Charsets.UTF_8) } ?: error("$name is not bundled")

    private fun load(name: String): YamlConfiguration =
        YamlConfiguration.loadConfiguration(InputStreamReader(bundledText(name).byteInputStream(), Charsets.UTF_8))

    @Test
    fun `every step names a setting in config yml with a matching default`() {
        val config = load("config.yml")
        for (step in SetupCatalog.steps) {
            assertTrue(config.contains(step.configPath), "config.yml has no ${step.configPath} (step ${step.id})")
            when (step) {
                is SetupStep.Toggle ->
                    assertEquals(step.default, config.getBoolean(step.configPath), "${step.configPath} ships differently from its step")
                is SetupStep.Choice ->
                    assertTrue(step.optionFor(config.get(step.configPath)) != null, "${step.configPath} ships a value none of its options has")
            }
        }
        assertTrue(config.contains("setup.reminder"), "config.yml has no setup.reminder")
    }

    @Test
    fun `every step has its text in messages yml`() {
        val messages = load("messages.yml")
        for (step in SetupCatalog.steps) {
            assertTrue(messages.isString(step.titleKey), "messages.yml has no ${step.titleKey}")
            assertTrue(messages.contains(step.descKey), "messages.yml has no ${step.descKey}")
            if (step is SetupStep.Choice) {
                step.options.forEach { assertTrue(messages.isString(it.labelKey), "messages.yml has no ${it.labelKey}") }
            }
        }
        listOf(
            "reminder", "reminder-resume", "skipped", "paused", "stopped", "usage", "missing-option", "invalid-step",
            "intro", "complete", "step-title", "chat-header", "currently", "state-on", "state-off", "buttons.choose.tooltip",
        ).forEach { assertTrue(messages.contains("setup.$it"), "messages.yml has no setup.$it") }
        listOf("turn-on", "turn-off", "back", "skip", "pause", "stop").forEach {
            assertTrue(messages.isString("setup.buttons.$it.label"), "messages.yml has no setup.buttons.$it.label")
        }
    }

    @Test
    fun `changing every step keeps the comments in config yml`() {
        val file = Files.createTempFile("betterend-config", ".yml").toFile()
        try {
            val original = bundledText("config.yml")
            file.writeText(original)
            val config = YamlConfiguration.loadConfiguration(file)
            for (step in SetupCatalog.steps) {
                when (step) {
                    is SetupStep.Toggle -> config.set(step.configPath, !step.default)
                    is SetupStep.Choice -> config.set(step.configPath, step.options.last().value)
                }
            }
            config.save(file)
            val comments = { text: String -> text.lines().map { it.trim() }.filter { it.startsWith("#") } }
            assertEquals(comments(original), comments(file.readText()))
        } finally {
            file.delete()
        }
    }
}
