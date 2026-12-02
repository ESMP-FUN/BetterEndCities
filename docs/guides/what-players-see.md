# What players see

Your players don't need to learn anything new. This page walks through a visit
to Emerald SMP's first city from a normal player's side, so you know what to
expect and what to tell them.

{% hint style="warning" %}
**Testing this yourself?** Do it on an account that is not an operator. Ops
are let through the city's protection, so as an op a lot of this looks broken
when it isn't.
{% endhint %}

## The elytra frame

The ship's treasure room looks exactly like vanilla: the elytra in its frame,
a chest on each side. The plugin adds a small note above the frame with the
price:

<figure><img src="../.gitbook/assets/player-frame.png" alt="The ship's treasure room: the elytra in its frame, a chest each side, and the note Elytra costs 4 x Shulker Shell above"><figcaption></figcaption></figure>

When claims are free the note says "Punch to claim your Elytra" instead.

## Checking the price

Right-clicking the frame doesn't turn the elytra. It tells the player their
price in chat:

<figure><img src="../.gitbook/assets/player-price.png" alt="Chat: This elytra costs 4 x Shulker Shell. Punch the frame to buy it."><figcaption></figcaption></figure>

The same line shows if they punch the frame without enough of the item or
levels. Nothing is taken then.

## Claiming

With four shulker shells in their inventory, the player punches the frame. The
shells are taken, an elytra goes straight into their inventory, and the frame
keeps its own for the next player:

<figure><img src="../.gitbook/assets/player-claimed.png" alt="The frame still holding its elytra, the player holding a new one, and Elytra claimed. Happy flying! above the hotbar"><figcaption></figcaption></figure>

If their inventory is full, the elytra drops at their feet.

## Claiming twice

On Emerald SMP each player can take one elytra per ship. Punching the same
frame again says so just above the hotbar:

<figure><img src="../.gitbook/assets/player-already-claimed.png" alt="Above the hotbar: You've already claimed this ship's elytra."><figcaption></figcaption></figure>

Another ship means another elytra. [Elytra frames and prices](elytra-claims.md)
covers the other claim rules.

## Their own loot

Opening one of the city's chests shows **End City Loot**:

<figure><img src="../.gitbook/assets/player-loot.png" alt="A chest window titled End City Loot holding a diamond and a pickaxe"><figcaption></figcaption></figure>

This is the player's own copy. Whatever they take or leave only changes their
copy; the next player finds the chest full. The ship's brewing stand works the
same way. [Per-player loot](per-player-loot.md) explains when it fills up again.

## Protection

Trying to break or build in the city is stopped, and a note above the hotbar
says why:

<figure><img src="../.gitbook/assets/player-protected.png" alt="A player mining the ship's wall with a pickaxe, and This End City is protected. above the hotbar"><figcaption></figcaption></figure>

When only the ship is protected, the note says "The End Ship is protected." on
the ship and "The city's loot chests can't be broken." at a city chest. The space between towers stays free to build in.
[Protection](protection.md) has the details.

Next: [The settings menu](../getting-started/config-menu.md).
