package com.esmpfun.betterend.adapter.v26_4

import com.esmpfun.betterend.BetterEnd
import com.esmpfun.betterend.adapter.v26_3.Adapter26_3
import com.esmpfun.betterend.listeners.ProtectionListener
import io.papermc.paper.datacomponent.DataComponentTypes
import io.papermc.paper.datacomponent.item.TooltipDisplay
import org.bukkit.Material
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.block.BlockFadeEvent
import org.bukkit.event.entity.EntityChangeBlockEvent
import org.bukkit.inventory.ItemStack

/**
 * 26.4: as 26.3, plus menu items that keep their lore lines (the 26.4 client re-wraps every
 * tooltip line wider than 170 pixels unless the item says not to) and brittle ice.
 */
class Adapter26_4 : Adapter26_3() {
    override val versions = "26.4"

    override fun registerListeners(plugin: BetterEnd, protection: ProtectionListener) {
        super.registerListeners(plugin, protection)
        plugin.server.pluginManager.registerEvents(BrittleIceProtectionListener(protection), plugin)
    }

    override fun menuItem(item: ItemStack): ItemStack {
        if (item.isEmpty) return item
        val current = item.getData(DataComponentTypes.TOOLTIP_DISPLAY)
        if (current != null && !current.splitLines()) return item
        val display = TooltipDisplay.tooltipDisplay().splitLines(false)
        if (current != null) {
            display.hideTooltip(current.hideTooltip()).hiddenComponents(current.hiddenComponents())
        }
        return item.clone().apply { setData(DataComponentTypes.TOOLTIP_DISPLAY, display.build()) }
    }
}

/**
 * Brittle ice cracks under a player and then breaks, and a crack spreads to brittle ice next
 * to it. Mobs cracking it are already refused by the shared protection.
 */
class BrittleIceProtectionListener(private val protection: ProtectionListener) : Listener {

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onCrack(event: EntityChangeBlockEvent) {
        val player = event.entity as? Player ?: return
        if (event.block.type != Material.BRITTLE_ICE || protection.canBypass(player)) return
        if (protection.guards(event.block)) event.isCancelled = true
    }

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onBreak(event: BlockFadeEvent) {
        if (event.block.type != Material.BRITTLE_ICE) return
        if (protection.guards(event.block)) event.isCancelled = true
    }
}
