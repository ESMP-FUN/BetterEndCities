package com.esmpfun.betterend.setup

import com.esmpfun.betterend.BetterEnd
import com.esmpfun.betterend.gui.CurrencyPickerView
import com.esmpfun.betterend.gui.dialog.BeDialogs
import io.papermc.paper.dialog.Dialog
import io.papermc.paper.registry.data.dialog.ActionButton
import io.papermc.paper.registry.data.dialog.DialogBase
import io.papermc.paper.registry.data.dialog.body.DialogBody
import io.papermc.paper.registry.data.dialog.type.DialogType
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.format.NamedTextColor
import net.kyori.adventure.text.format.TextDecoration
import net.kyori.adventure.text.minimessage.MiniMessage
import org.bukkit.entity.Player

/** The tour as Paper Dialog screens, one per step. `SetupCommand` creates it behind a class check. */
@Suppress("UnstableApiUsage")
class SetupTourDialog(
    private val plugin: BetterEnd,
    private val controller: SetupController,
) : SetupTour {

    private val messages = plugin.messages
    // The longer choices are cut off at the usual 120.
    private val BUTTON_WIDTH = 200
    private val mm = MiniMessage.miniMessage()

    override fun intro(player: Player) {
        val begin = button(player, "setup.welcome.start", NamedTextColor.GREEN, "steps" to controller.stepCount) {
            render(player, 0)
        }
        val skip = button(player, "setup.welcome.skip", NamedTextColor.YELLOW) {
            controller.markComplete()
            controller.stop(player.uniqueId)
            player.sendMessage(messages.get("setup.skipped"))
            player.closeDialog()
        }
        val close = BeDialogs.closeButton(plugin, player, "setup.welcome.close")
        show(player, BeDialogs.title(plugin, "setup.welcome.title"), BeDialogs.body(plugin, "setup.welcome.body"), listOf(begin, skip), close, 1)
    }

    override fun render(player: Player, index: Int) {
        val step = controller.stepAt(index) ?: run { complete(player); return }
        controller.jumpTo(player.uniqueId, index)

        val body = mutableListOf<DialogBody>()
        body += DialogBody.plainMessage(messages.get(step.titleKey).colorIfAbsent(NamedTextColor.YELLOW).decorate(TextDecoration.BOLD))
        body += BeDialogs.body(plugin, step.descKey)
        body += DialogBody.plainMessage(
            messages.get("setup.currently", "value" to mm.deserialize(currentText(messages, controller, step))).colorIfAbsent(NamedTextColor.GRAY)
        )

        val buttons = mutableListOf<ActionButton>()
        when (step) {
            is SetupStep.Toggle -> {
                buttons += button(player, "setup.buttons.turn-on", NamedTextColor.GREEN) { controller.applyToggle(step.configPath, true); next(player) }
                buttons += button(player, "setup.buttons.turn-off", NamedTextColor.RED) { controller.applyToggle(step.configPath, false); next(player) }
            }
            is SetupStep.Choice -> step.options.forEach { opt ->
                buttons += BeDialogs.button(messages.get(opt.labelKey), NamedTextColor.AQUA, messages.get("setup.buttons.choose.tooltip"), BUTTON_WIDTH) { _ ->
                    onPlayer(player) { controller.applyChoice(step.configPath, opt.value); next(player) }
                }
            }
        }
        if (index > 0) buttons += button(player, "setup.buttons.back", NamedTextColor.GRAY) { render(player, controller.back(player.uniqueId)) }
        buttons += button(player, "setup.buttons.skip", NamedTextColor.GRAY) { next(player) }
        buttons += button(player, "setup.buttons.stop", NamedTextColor.RED) {
            controller.stop(player.uniqueId)
            player.closeDialog()
            player.sendMessage(messages.get("setup.stopped"))
        }
        val pause = button(player, "setup.buttons.pause", NamedTextColor.YELLOW) {
            controller.pause(player.uniqueId)
            player.closeDialog()
            player.sendMessage(messages.get("setup.paused"))
        }

        val title = BeDialogs.title(plugin, "setup.step-title", "number" to index + 1, "total" to controller.stepCount)
        show(player, title, body, buttons, pause, 2)
    }

    override fun complete(player: Player) {
        controller.markComplete()
        val menu = button(player, "setup.finish.menu", NamedTextColor.GREEN) { BeDialogs.openMainMenu(plugin, player) }
        val pickItem = button(player, "setup.finish.cost-item", NamedTextColor.GOLD) {
            player.closeDialog()
            CurrencyPickerView(plugin).open(player)
        }
        val close = BeDialogs.closeButton(plugin, player, "setup.finish.done")

        val hours = plugin.config.getInt("loot.refresh-hours", 12)
        val refresh = if (hours <= 0) messages.get("setup.finish.refresh-never")
        else messages.get("setup.finish.refresh-every", "hours" to hours)
        val body = BeDialogs.body(
            plugin, "setup.finish.body",
            "mode" to messages.get("claim-modes.${plugin.elytraClaimManager.mode().key}"),
            "cost" to BeDialogs.costLine(plugin, "setup.finish"),
            "hours" to hours,
            "refresh" to refresh,
        )
        show(player, BeDialogs.title(plugin, "setup.finish.title"), body, listOf(menu, pickItem), close, 2)
    }

    private fun next(player: Player) {
        val next = controller.advance(player.uniqueId)
        if (next == null) complete(player) else render(player, next)
    }

    // The click may arrive off the player's thread; settings and screens change on it.
    private fun onPlayer(player: Player, action: () -> Unit) {
        plugin.scheduler.runAtEntity(player, Runnable { if (player.isOnline) action() })
    }

    private fun button(player: Player, key: String, color: NamedTextColor, vararg values: Pair<String, Any?>, action: () -> Unit): ActionButton =
        BeDialogs.button(plugin, key, color, *values, width = BUTTON_WIDTH) { _ -> onPlayer(player, action) }

    private fun show(player: Player, title: Component, body: List<DialogBody>, buttons: List<ActionButton>, exit: ActionButton, columns: Int) {
        val base = DialogBase.builder(title)
            .body(body)
            .pause(false)
            .canCloseWithEscape(true)
            .afterAction(DialogBase.DialogAfterAction.NONE)
            .build()
        player.showDialog(Dialog.create { it.empty().base(base).type(DialogType.multiAction(buttons, exit, columns)) })
    }
}
