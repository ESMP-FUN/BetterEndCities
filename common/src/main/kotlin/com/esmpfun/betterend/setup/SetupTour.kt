package com.esmpfun.betterend.setup

import org.bukkit.entity.Player

/** A way of showing the tour: Paper's Dialog screens or clickable chat. */
interface SetupTour {
    /** The first screen when the tour starts from the top. */
    fun intro(player: Player)
    fun render(player: Player, index: Int)
    fun complete(player: Player)
}
