package com.esmpfun.betterend.commands

import com.esmpfun.betterend.BetterEnd
import com.esmpfun.betterend.setup.SetupController
import com.esmpfun.betterend.setup.SetupStep
import com.esmpfun.betterend.setup.SetupTour
import com.esmpfun.betterend.setup.SetupTourChat
import com.esmpfun.betterend.setup.SetupTourDialog
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player

/**
 * `/betterend setup`, the opt-in settings tour: `setup` starts it or picks up where it was left,
 * `setup start` begins again from the top. The chat buttons call back with
 * enable|disable|skip|prev|pause <step>, set <step> <option> and stop.
 */
class SetupCommand(
    private val plugin: BetterEnd,
    private val controller: SetupController,
) {
    private val messages = plugin.messages
    private val chatTour = SetupTourChat(messages, controller)

    // Checked by name first, so a server without the Dialog API never links the Dialog screens.
    private val dialogTour: SetupTour? =
        if (runCatching { Class.forName("io.papermc.paper.dialog.Dialog") }.isSuccess) SetupTourDialog(plugin, controller) else null

    private val tour: SetupTour get() = dialogTour ?: chatTour

    fun execute(sender: CommandSender, args: List<String>) {
        val player = sender as? Player ?: return sender.sendMessage(messages.get("command.setup-players-only"))

        when (args.getOrNull(0)?.lowercase()) {
            null -> carryOnOrStart(player)
            "start" -> startTour(player)
            "continue", "resume" -> carryOnOrStart(player)
            "enable" -> applyToggle(player, args, enabled = true)
            "disable" -> applyToggle(player, args, enabled = false)
            "skip" -> indexArg(player, args)?.let { renderNext(player, it) }
            "set" -> applyChoice(player, args)
            "prev" -> indexArg(player, args)?.let { chatTour.render(player, (it - 1).coerceAtLeast(0)) }
            "pause" -> indexArg(player, args)?.let {
                controller.jumpTo(player.uniqueId, it)
                controller.pause(player.uniqueId)
                player.sendMessage(messages.get("setup.paused"))
            }
            "stop" -> {
                controller.stop(player.uniqueId)
                player.sendMessage(messages.get("setup.stopped"))
            }
            else -> player.sendMessage(messages.get("setup.usage"))
        }
    }

    private fun startTour(player: Player) {
        controller.start(player.uniqueId)
        tour.intro(player)
    }

    private fun carryOnOrStart(player: Player) {
        val uuid = player.uniqueId
        when {
            controller.hasPaused(uuid) -> tour.render(player, controller.resume(uuid))
            controller.openIndex(uuid) != null -> tour.render(player, controller.currentIndex(uuid))
            else -> startTour(player)
        }
    }

    private fun applyToggle(player: Player, args: List<String>, enabled: Boolean) {
        val index = indexArg(player, args) ?: return
        (controller.stepAt(index) as? SetupStep.Toggle)?.let { controller.applyToggle(it.configPath, enabled) }
        renderNext(player, index)
    }

    private fun applyChoice(player: Player, args: List<String>) {
        val index = indexArg(player, args) ?: return
        val optionId = args.getOrNull(2) ?: return player.sendMessage(messages.get("setup.missing-option"))
        val choice = controller.stepAt(index) as? SetupStep.Choice
        val opt = choice?.options?.firstOrNull { it.optionId == optionId }
        if (choice != null && opt != null) controller.applyChoice(choice.configPath, opt.value)
        renderNext(player, index)
    }

    private fun indexArg(player: Player, args: List<String>): Int? {
        val i = args.getOrNull(1)?.toIntOrNull()
        if (i == null || i < 0 || i >= controller.stepCount) {
            player.sendMessage(messages.get("setup.invalid-step"))
            return null
        }
        return i
    }

    /** The chat buttons carry on in chat. */
    private fun renderNext(player: Player, index: Int) {
        controller.jumpTo(player.uniqueId, index)
        if (controller.advance(player.uniqueId) == null) chatTour.complete(player) else chatTour.render(player, index + 1)
    }
}
