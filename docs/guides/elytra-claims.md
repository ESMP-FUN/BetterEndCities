# Elytra frames and prices

Punching the End Ship's elytra frame gives the player a new elytra, and the
frame keeps its own for the next player. This page covers who can claim, what
it costs, and how to change both.

## How the frame behaves

* Players can't break the ship's frame, and explosions, mobs and arrows can't
  knock it down or empty it.
* Its elytra can't be taken out and kept. A punch hands out a new one instead.
* Right-clicking it shows the player's price instead of turning the elytra.
* Only the frame that came with the ship works this way. **Frames players hang
  themselves stay normal.**

## Claim rules

`elytra.claim-mode`, or **Who can claim, how often** in the menu:

| Choice | What happens | Good for |
|---|---|---|
| **Once per ship** (`per-ship`) | One elytra per player from each ship | **Default.** Finding more ships still pays off |
| **Again after each loot refresh** (`per-refresh`) | Claim again each time that city's loot comes back | Elytras players come back for |
| **Once per player, total** (`global`) | One elytra per player, ever | Keeping elytras rare |

Changing the rule keeps the claims already made. To let everyone claim from one
ship again, run `/betterend clearclaims <city number>`.

## Claim cost

A claim can cost an item, experience levels, or both. Free is the default.

### Step 1 - Pick the item

The cost item is a **shulker shell** until you pick another. To change it, open
`/betterend` and click **Choose Cost Item**. A chest window opens with the
current cost item in the middle:

<figure><img src="../.gitbook/assets/cost-picker.png" alt="The Elytra Cost Item window with the shulker shell in the middle and its tooltip: shift-click an item in your inventory to make it the cost"><figcaption></figcaption></figure>

1. **Shift-click** an item in your own inventory, the rows below. It is copied
   as the cost; you keep it.
2. Click **Save & set amount** (the green block). The Elytra Frames page opens.

Names, enchantments and custom items from other plugins are stored exactly, so
a plain diamond won't pay for a named "Elytra Voucher". **Reset to default**
(the red item) puts the shulker shell back, and the barrier closes the window
without saving.

### Step 2 - Set the amount and levels

On the **Elytra Frames** page:

* **Cost** is how many of the item a claim takes, `0` for no item. It can't go
  past what the item stacks to: 64 for most items, 16 for ender pearls.
* **XP levels per claim** is taken on top of the item, `0` for none.

Click **Save**. The note above every loaded frame updates straight away.

If a player can't pay, nothing is taken and they are told the price.

{% hint style="warning" %}
**Don't edit `elytra.cost.item` in `config.yml` by hand.** It holds a whole
item in a coded form, not a name. Use **Choose Cost Item**.
{% endhint %}

### Doubling price

Turn on **Price doubles with each elytra bought** (`elytra.cost.double-each-claim`)
and each elytra a player buys costs double the one before: 10 levels, then 20,
then 40. Items double the same way. A purchase stops counting once
`loot.refresh-hours` has passed since it, so the price drops back over time.
With `loot.refresh-hours: 0`, purchases count forever.

### Ideas

* **Shulker shells**, the default: players earn them in the city itself.
* **Ender pearls**: something the End gives plenty of.
* **A shop voucher**: sell an "Elytra Voucher" item and let your shop plugin
  set the price.
* **Experience levels only**: no item at all; turn on doubling to slow down
  repeat buyers.

## The note and the shimmer

* **Floating hint above the frame** (`elytra.text-display`, on): the price, or
  "Punch to claim your Elytra" when it's free.
* **Shimmer around the frame** (`elytra.frame-aura`, off): a faint shimmer of
  particles when a player is near, so the frame gets noticed.

Both only change the look. Claiming works the same with them off.

## Better Anti-Dupe

With [Better Anti-Dupe](https://github.com/ESMP-FUN/BetterAntiDupe) installed,
each claimed elytra is marked as the claimer's own, so it's never flagged as a
copy. Nothing to set up. The cost-item window warns you if you pick an item
Better Anti-Dupe watches, because nobody could pay with it.

## Commands

| Command | What it does |
|---|---|
| `/betterend clearclaims <id>` | Let everyone claim from that city's ship again |
| `/betterend info <id>` | Shows whether the city has a ship |

`clearclaims` leaves loot and blocks alone. Use it for an event, or after
changing the price.

Next: [Per-player loot](per-player-loot.md).
