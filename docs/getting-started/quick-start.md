# Run the setup tour

The tour asks about the plugin's main settings one at a time, in plain words,
and every answer works straight away. Twelve questions, about two minutes.

## Step 1 - Open the tour

In game, as an operator, click **[setup tour]** in the chat hint, or run:

```
/betterend setup
```

A welcome window opens:

<figure><img src="../.gitbook/assets/tour-welcome.png" alt="The welcome window with Start the tour, Skip, defaults are fine, and Close"><figcaption></figcaption></figure>

* **Start the tour** goes to the first question.
* **Skip, defaults are fine** closes it and stops the join hint. Everything
  already works.
* **Close** closes it for now; the hint comes back on a later join.

## Step 2 - Read one question

Click **Start the tour**. Every question looks like this:

<figure><img src="../.gitbook/assets/tour-elytra.png" alt="Question 1 of 12, Renewable elytra frames?, with Turn on, Turn off, Skip, Stop and Pause"><figcaption></figcaption></figure>

* **The top line** says where you are, here question 1 of 12.
* **The yellow line** is the question, with what it does underneath.
* **Currently** shows the setting as it is now.
* **Turn on** and **Turn off** save your answer and go to the next question.
* **Skip** goes on and leaves the setting as it is. **Back** goes to the
  question before.
* **Pause** closes the tour; `/betterend setup` carries on from the same
  question later, even after a restart. **Stop** ends it.

Emerald SMP wants renewable elytras, so it clicks **Turn on**.

## Step 3 - Decide who can claim

Some questions have a row of choices instead of on and off:

<figure><img src="../.gitbook/assets/tour-claim-mode.png" alt="Question 2 of 12, Who can claim, how often?, with three choices"><figcaption></figcaption></figure>

* **Once per ship.** Each player can take one elytra from each ship. Finding
  another ship means another elytra. This is the default.
* **Again after each loot refresh.** A player can claim from the same ship
  again each time that city's loot comes back.
* **Once per player, total.** One elytra per player, ever, from any ship.

Emerald SMP clicks **Once per ship**.

## Step 4 - Put a price on it

Questions 3 and 4 set what a claim costs. Question 3 is how many of the cost
item a claim takes:

<figure><img src="../.gitbook/assets/tour-cost.png" alt="Question 3 of 12, How many of the cost item does a claim take?, Free, 1, 2, 4, 8 and 16"><figcaption></figcaption></figure>

The cost item is a **shulker shell** until you pick another one. Emerald SMP
clicks **4**, so an elytra costs four shulker shells: something a player earns
by fighting through the city first.

Question 4 adds experience levels on top. Emerald SMP clicks **None**.

{% hint style="info" %}
**Want a different item?** The tour's last window has a **Choose Cost Item**
button. [Elytra frames and prices](../guides/elytra-claims.md#claim-cost) shows
how it works.
{% endhint %}

Question 5 asks about the floating note above the frame that shows the price.
Click **Turn on**.

## Step 5 - Decide when loot comes back

Question 6 turns on per-player loot: every player gets their own copy of each
city chest. Click **Turn on**. Question 7 then asks how long before a city's
loot comes back:

<figure><img src="../.gitbook/assets/tour-refresh.png" alt="Question 7 of 12, When does a city's loot come back?, from Never to After a week"><figcaption></figcaption></figure>

Each city counts down on its own, starting when someone first loots it. Emerald
SMP keeps **After 12 hours**. Pick **Never** if each player should loot each
chest only once.

## Step 6 - Choose what is protected

Question 8 turns protection on. Question 9 asks how much of the city it covers:

<figure><img src="../.gitbook/assets/tour-scope.png" alt="Question 9 of 12, What is protected?, The whole city or Only the ship and the city's chests"><figcaption></figcaption></figure>

* **The whole city.** Every tower, bridge and the ship.
* **Only the ship and the city's chests.** Towers and bridges are left open.

Emerald SMP clicks **The whole city**. Question 10 asks whether to tell a
player why their break was stopped; click **Turn on**.

## Step 7 - Saved copies

Question 11 saves a copy of each city when it's found, so you can put it back
later. Click **Turn on**. The last question is the one to think about:

<figure><img src="../.gitbook/assets/tour-auto-reset.png" alt="Question 12 of 12, Put a city's blocks back every time its loot comes back?, Currently: Off"><figcaption></figcaption></figure>

With this on, every loot refresh also rebuilds the city from its copy. That
undoes griefing, but it erases anything players built there and can trap a
player who is inside. Emerald SMP's players build in cities, so it clicks
**Turn off**.

## Step 8 - Done

The last window sums up the main choices:

<figure><img src="../.gitbook/assets/tour-finish.png" alt="Setup complete: Elytra once per ship, a claim costs 4 x Shulker Shell, loot comes back after 12 hours"><figcaption></figcaption></figure>

* **Open the menu** opens `/betterend`, where every setting lives.
* **Choose Cost Item** picks a different cost item from your inventory.
* **Done** closes the window.

To run the tour again from the top, use `/betterend setup start`.

Next: [Your first End City](first-city.md).
