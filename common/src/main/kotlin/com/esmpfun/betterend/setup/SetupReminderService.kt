package com.esmpfun.betterend.setup

import com.esmpfun.betterend.BetterEnd
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerJoinEvent

/**
 * A gentle hint toward `/betterend setup` when an admin joins: at most weekly and
 * [MAX_REMINDERS] times, never again once the tour is opened, plus one follow-up a week after
 * a Stop. Switched off with `setup.reminder`.
 */
class SetupReminderService(
    private val plugin: BetterEnd,
    private val state: SetupState,
) : Listener {

    @EventHandler(priority = EventPriority.MONITOR)
    fun onPlayerJoin(event: PlayerJoinEvent) {
        if (!plugin.config.getBoolean("setup.reminder", true)) return
        if (state.completed) return
        val player = event.player
        if (!player.hasPermission(PERMISSION)) return
        val now = System.currentTimeMillis()

        if (state.touched) {
            if (state.followUpEpoch != 0L && !state.followUpShown && now >= state.followUpEpoch) {
                later(player) {
                    player.sendMessage(plugin.messages.get("setup.reminder-resume"))
                    state.followUpShown = true
                }
            }
            return
        }

        if (state.reminderCount >= MAX_REMINDERS) return
        if (now - state.lastReminderEpoch < WEEK_MS) return
        later(player) {
            player.sendMessage(plugin.messages.get("setup.reminder"))
            state.reminderCount = state.reminderCount + 1
            state.lastReminderEpoch = now
        }
    }

    /** Three seconds later, once the join messages have settled. */
    private fun later(player: Player, action: () -> Unit) {
        plugin.scheduler.runAtEntityLater(player, Runnable { if (player.isOnline) action() }, 60L)
    }

    companion object {
        const val PERMISSION = "betterend.admin"
        const val MAX_REMINDERS = 3
        const val WEEK_MS = 7L * 24 * 60 * 60 * 1000
    }
}
