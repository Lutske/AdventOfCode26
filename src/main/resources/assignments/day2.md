--- Day 1: Dusty Shed ---
"So, you know how we've been having such bad weather?" The Elf's hat is almost blown off her head as she leads you further into the outskirts of the North Pole complex. "The planes haven't been able to fly for a while, which means we're getting quite low on supplies. If we don't get new parts soon, we won't have time to make all the presents for Christmas!"

She leads you around a corner and toward a building you've never been inside. "Of course, we haven't always used planes." You almost trip over a long piece of metal as she slowly pushes open a rusty door on the side of the building. It takes your vision a few moments to adjust to the darkness; at first, all you can make out is dust and cobwebs.

"That brings us to our backup plan." You finally manage to resolve the large machine in the middle of the room: it's a giant Christmas train! Elves are hurriedly cleaning, organizing, loading, and otherwise preparing the train for immediate departure.

The Elf carefully leads you through the chaos. "There's an old rail network that reaches enough of the important facilities near here to get us what we need, if you're quick." Clearly, the Elves have already decided that you will be going on this mission.

To save Christmas, the Elves need you to return with the supplies they need by December 12th.

Collect stars by solving puzzles. Two puzzles will be made available on each day; the second puzzle is unlocked when you complete the first. Each puzzle grants one star. Good luck!

There are only six more types of things that the Elves need to find and load on the train before it can depart. All of the crates, tanks, boxes, and bins are labeled with the ID number of the type of thing they contain; the Elves have even found a list of each container's ID number (your puzzle input) for you to reference.

Unfortunately, although there was clearly a careful inventory management system at work here once, those records seem to have been lost, and so nobody remembers what each ID actually means.

You approach a group of Elves searching for the contraptions, gizmos, and apparatuses. They have had no luck searching through the hundreds of crates, but one of the Elves seems to recall that they used to have a lot of apparatuses and gizmos and contraptions.

Maybe there's a faster way to find what they're looking for: identify the three most common IDs in the list. For example:

57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
In this list, the three most common IDs are 76, 57, and 43. Surely, these are the IDs for the gizmos, contraptions, and apparatuses! (Multiplying these IDs together gives 186276.)

Analyze your list of IDs. What do you get if you multiply together the three IDs which appear most often?

--- Part Two ---
That worked perfectly! The Elves quickly locate all the contraptions, apparatuses, and gizmos they need.

While they're loaded onto the train, you go to help the Elves looking for the remaining three types of things they need: thingamabobs, thingamajigs, and screws. One of the Elves vaguely recalls her grandfather complaining about how he had to walk all the way across the shed every time he needed a thingamajig, thingamabob, or a screw, since there were always so few containers of each.

This time, you'll need to identify the three least common IDs in the list. In the example list above, the three least common IDs are 45, 78, and 55; these multiply together to produce 193050.

Analyze your list of IDs again. What do you get if you multiply together the three IDs which appear least often?

--- Part Two ---
Unfortunately, you've confirmed the Elves' suspicions: this program simply won't take the robot far enough.

The Elves would just give the robot a longer program, but some of the keys on their keyboard are broken, so they can't type the letters they need. The only thing they can do is rearrange the colors in the existing program.

However, they do know a trick for making the robot travel long distances. Whenever the robot is about to move, it should always get the instruction that would cause it to move the furthest. So, if the robot is at an orange waypoint, it would be best if the robot's next instruction were o (for distance 6); if there aren't any o instructions left, the next-best instruction would be r (for distance 5), and so on.

So, your job is to rearrange the colors in the robot's program so that each color causes the robot to move as far as possible. For example, suppose the robot had an initial program of rybryb:

The robot starts at a red waypoint.
The first instruction in the rearranged program could be r (distance 6), y (distance 2), or b (distance 4), so the first instruction should be r.
The next instruction could again be r (distance 6), y (distance 2), or b (distance 4), so the next instruction should be r.
Next, there are no more r instructions left to use; the options are y (distance 2) or b (distance 4). So, the next instruction should be b.
Now, the options are b (distance 6) or y (distance 4), so the next instruction should again be b.
Finally, the only instructions left are all y, so the last two instructions will both be y (distance 4, then distance 6).
So, the program rybryb could be rearranged into rrbbyy, giving a total distance of 32.

Here are a few more examples:

The program vrvbvg could be rearranged into rvvvbg, a total distance of 33.
The program groovyyoyo could be rearranged for a total distance of 55.
The program roygbvroygbvroygbv could be rearranged for a total distance of 103.
Use the Elves' trick to rearrange the instructions in the program. Starting at a red waypoint, what distance would the rearranged program cause the robot to travel?