# Your first End City

There is nothing to register by hand. The first time a player gets near an End
City, the plugin finds it and starts looking after it.

## Step 1 - Go to an End City

Fly or walk to any End City, the way players would. As soon as the city loads,
staff get a line in chat:

<figure><img src="../.gitbook/assets/discovery-message.png" alt="Chat: [BetterEndCities] Discovered End City #1 world_the_end [1322 60 1] 101 pieces"><figcaption></figcaption></figure>

* **#1** is the city's number. Commands use it.
* **world\_the\_end** is the world it is in.
* **The green coordinates** are a button: click them to teleport to the city.
* **101 pieces** is how many towers, bridges and rooms it has.

The console gets the same line. Only staff with `betterend.discovery.notify`
see it in chat; ops have it.

From this moment the city is working: its chests give every player their own
loot, its ship's frame hands out elytras, its blocks are protected and a copy
of it is saved.

{% hint style="info" %}
**Nothing showed up?** The city has to load in. Flying past fast can outrun
that, so stop for a moment near it. More in
[Troubleshooting](../troubleshooting.md#cities-arent-being-found).
{% endhint %}

## Step 2 - See your cities

```
/betterend list
```

<figure><img src="../.gitbook/assets/command-list.png" alt="End Cities (1): #1 world_the_end [1322 60 1], 101 pieces, ship, snapshot saved"><figcaption></figcaption></figure>

Each city has one line: its number, world, a teleport button, its size, **ship**
if it has an End Ship, and **snapshot saved** if a copy of it is saved. Not
every city has a ship.

## Step 3 - Look at one city

```
/betterend info 1
```

<figure><img src="../.gitbook/assets/command-info.png" alt="End City #1: world, bounds, 101 pieces, End Ship yes, Snapshot saved, Loot cycle started 0h ago"><figcaption></figcaption></figure>

* **Bounds** are the two far corners of the city.
* **End Ship** says whether it has a ship, and so an elytra frame.
* **Snapshot** says whether a copy is saved for resets.
* **Loot cycle** shows how long ago its loot countdown started. It only shows
  once someone has opened one of its chests.

`/betterend tp 1` takes you to the top of the city's first tower. Press Tab
after any of these commands to fill in a city number.

{% hint style="success" %}
**Standing inside a city?** Leave the number out: `/betterend info` uses the
city you are in.
{% endhint %}

Next: [What players see](../guides/what-players-see.md).
