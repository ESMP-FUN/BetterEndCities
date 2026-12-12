package com.esmpfun.betterend.adapter

import com.esmpfun.betterend.BetterEnd
import com.esmpfun.betterend.listeners.ProtectionListener
import org.bukkit.inventory.ItemStack

/** What one group of Minecraft versions does differently. Picked by [ServerAdapters]. */
interface ServerAdapter {
    /** The versions this adapter is for, as a server owner reads them, e.g. "26.3". */
    val versions: String

    /** Registers the listeners only these versions can have. */
    fun registerListeners(plugin: BetterEnd, protection: ProtectionListener) {}

    /** The copy of [item] a player sees in a menu. */
    fun menuItem(item: ItemStack): ItemStack = item
}

/** 26.1 and 26.2: everything lives in the shared code. */
class BaseAdapter : ServerAdapter {
    override val versions = "26.1 and 26.2"
}
