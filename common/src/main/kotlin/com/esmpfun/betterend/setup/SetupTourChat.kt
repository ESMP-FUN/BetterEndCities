package com.esmpfun.betterend.setup

import com.esmpfun.betterend.messages.Messages
import org.bukkit.entity.Player

/**
 * The clickable-chat tour, used where Paper's Dialog API is missing. Each button is a
 * `/betterend setup <action> <step>` command, so a step renders from its number alone.
 */
class SetupTourChat(
    private val messages: Messages,
    private val controller: SetupController,
) : SetupTour {

    override fun intro(player: Player) {
        messages.rawLines("setup.intro").forEach { player.sendRichMessage(it) }
        render(player, 0)
    }

    override fun render(player: Player, index: Int) {
        val step = controller.stepAt(index) ?: run { complete(player); return }
        val sb = StringBuilder()
        sb.append(messages.raw("setup.chat-header", "number" to index + 1, "total" to controller.stepCount)).append("\n")
        sb.append("<yellow><bold>").append(messages.raw(step.titleKey)).append("</bold>\n")
        messages.rawLines(step.descKey).forEach { sb.append("<gray>").append(it).append("\n") }
        sb.append("\n").append(currentLine(step)).append("\n")
        sb.append(buttons(step, index))
        player.sendRichMessage(sb.toString())
    }

    override fun complete(player: Player) {
        controller.markComplete()
        player.sendRichMessage(messages.rawLines("setup.complete").joinToString("\n"))
    }

    private fun currentLine(step: SetupStep): String = messages.raw("setup.currently", "value" to currentText(messages, controller, step))

    private fun buttons(step: SetupStep, index: Int): String {
        val b = StringBuilder()
        when (step) {
            is SetupStep.Toggle -> {
                b.append(link("/betterend setup enable $index", "<green>", "turn-on")).append(" ")
                b.append(link("/betterend setup disable $index", "<red>", "turn-off"))
            }
            is SetupStep.Choice -> step.options.forEach { opt ->
                val label = messages.raw(opt.labelKey)
                b.append("<click:run_command:'/betterend setup set $index ${opt.optionId}'><hover:show_text:'")
                    .append(messages.raw("setup.buttons.choose.tooltip")).append("'><aqua>[").append(label)
                    .append("]</aqua></hover></click> ")
            }
        }
        b.append("\n")
        if (index > 0) b.append(link("/betterend setup prev $index", "<gray>", "back")).append("  ")
        b.append(link("/betterend setup skip $index", "<gray>", "skip"))
        b.append("\n")
        b.append(link("/betterend setup pause $index", "<yellow>", "pause")).append("  ")
        b.append(link("/betterend setup stop", "<red>", "stop"))
        return b.toString()
    }

    private fun link(command: String, color: String, button: String): String =
        "<click:run_command:'$command'><hover:show_text:'${messages.raw("setup.buttons.$button.tooltip")}'>" +
            "$color[${messages.raw("setup.buttons.$button.label")}]</hover></click>"
}

/** What the "Currently: ..." line shows for [step], as MiniMessage text. */
internal fun currentText(messages: Messages, controller: SetupController, step: SetupStep): String = when (step) {
    is SetupStep.Toggle -> messages.raw(if (controller.isEnabled(step.configPath, step.default)) "setup.state-on" else "setup.state-off")
    is SetupStep.Choice -> {
        val value = controller.currentValue(step.configPath)
        step.optionFor(value)?.let { messages.raw(it.labelKey) }
            ?: step.formatCurrent?.invoke(value)
            ?: value?.toString()
            ?: "?"
    }
}
