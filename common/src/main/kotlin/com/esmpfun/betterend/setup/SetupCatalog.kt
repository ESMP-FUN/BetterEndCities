package com.esmpfun.betterend.setup

/**
 * The settings `/betterend setup` walks through, in order: elytra frames and their price, then
 * loot, protection and snapshots. Every one applies straight away through [SetupController].
 * To add a step, add it here and its `setup.steps.<id>` text in messages.yml;
 * `SetupCatalogPathsTest` checks both exist.
 */
object SetupCatalog {

    val steps: List<SetupStep> = listOf(
        SetupStep.Toggle("elytra", "elytra.enabled", default = true),
        choice("claim-mode", "elytra.claim-mode", listOf("per-ship", "per-refresh", "global")),
        numbers("cost-amount", "elytra.cost.amount", listOf(0, 1, 2, 4, 8, 16)) { "$it" },
        numbers("cost-levels", "elytra.cost.levels", listOf(0, 5, 10, 20, 30)) { "$it levels" },
        SetupStep.Toggle("text-display", "elytra.text-display", default = true),

        SetupStep.Toggle("loot", "loot.enabled", default = true),
        numbers("refresh-hours", "loot.refresh-hours", listOf(0, 6, 12, 24, 48, 168)) { "$it hours" },

        SetupStep.Toggle("protection", "protection.enabled", default = true),
        choice("scope", "protection.scope", listOf("whole-city", "ship-only")),
        SetupStep.Toggle("notify-denied", "protection.notify-denied", default = true),

        SetupStep.Toggle("auto-capture", "snapshot.auto-capture", default = true),
        SetupStep.Toggle("auto-reset-on-refresh", "snapshot.auto-reset-on-refresh", default = false),
    )

    fun stepAt(index: Int): SetupStep? = steps.getOrNull(index)
    val count: Int get() = steps.size

    private fun choice(id: String, path: String, values: List<String>) = SetupStep.Choice(
        id, path,
        options = values.map { ChoiceOption(it, "setup.steps.$id.options.$it", it) },
    )

    private fun numbers(id: String, path: String, values: List<Int>, format: (Any?) -> String) = SetupStep.Choice(
        id, path,
        options = values.map { ChoiceOption("$it", "setup.steps.$id.options.$it", it) },
        formatCurrent = format,
    )
}
