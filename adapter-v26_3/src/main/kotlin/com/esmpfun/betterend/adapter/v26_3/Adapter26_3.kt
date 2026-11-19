package com.esmpfun.betterend.adapter.v26_3

import com.esmpfun.betterend.BetterEnd
import com.esmpfun.betterend.adapter.ServerAdapter
import com.esmpfun.betterend.listeners.ProtectionListener
import io.papermc.paper.event.entity.EntityBreakByEntityEvent
import io.papermc.paper.event.entity.EntityBreakEvent
import org.bukkit.entity.Cushion
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.entity.EntityPlaceEvent

/** 26.3: cushions, which are entities, so the block protection never sees them. */
open class Adapter26_3 : ServerAdapter {
    override val versions = "26.3"

    override fun registerListeners(plugin: BetterEnd, protection: ProtectionListener) {
        plugin.server.pluginManager.registerEvents(CushionProtectionListener(protection), plugin)
    }
}

class CushionProtectionListener(private val protection: ProtectionListener) : Listener {

    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onCushionPlace(event: EntityPlaceEvent) {
        if (event.entity !is Cushion) return
        if (protection.denyEntityPlace(event.entity.location, event.player)) event.isCancelled = true
    }

    // Only taking and explosions are refused. OBSTRUCTION and PHYSICS are the game clearing
    // a cushion that can't stay; refusing them would strand it. The by-entity event shares
    // this handler list, so it is read as a subclass here rather than listened to twice.
    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    fun onCushionBreak(event: EntityBreakEvent) {
        if (event.entity !is Cushion) return
        val byExplosion = when (event.cause) {
            EntityBreakEvent.RemoveCause.ENTITY -> false
            EntityBreakEvent.RemoveCause.EXPLOSION -> true
            else -> return
        }
        val remover = (event as? EntityBreakByEntityEvent)?.remover
        if (protection.denyEntityBreak(event.entity.location, remover, byExplosion)) event.isCancelled = true
    }
}
