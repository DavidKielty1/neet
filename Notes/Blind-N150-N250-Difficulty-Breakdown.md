# Blind 75 / NeetCode 150 / NeetCode 250 — difficulty breakdown

## Overview

These three lists nest: every Blind 75 problem is on NeetCode 150, and every NeetCode 150 problem is on NeetCode 250.

```
Layer            Meaning                                Problems
---------------  -------------------------------------  --------
Blind 75         Core interview set                           75
N150 additions   On NeetCode 150, not on Blind 75             75
N250 additions   On NeetCode 250, not on NeetCode 150        100
NeetCode 150     Blind 75 + N150 additions                   150
NeetCode 250     NeetCode 150 + N250 additions               250
```

Counts below use **NeetCode’s own difficulty labels** from the live practice lists ([Blind 75](https://neetcode.io/practice/practice/blind75), [NeetCode 150](https://neetcode.io/practice/practice/neetcode150), [NeetCode 250](https://neetcode.io/practice/practice/neetcode250)). Those labels can differ from LeetCode’s site difficulty. `Blind75.md` lists LeetCode difficulties as 22 Easy · 48 Medium · 5 Hard; NeetCode marks the same 75 as **19 Easy · 49 Medium · 7 Hard**.

---

## What the layers added

**Blind 75 is medium-heavy, with a modest easy share and few hards.** About one in four Blind 75 problems is Easy, and fewer than one in ten is Hard.

**NeetCode 150 made the set harder.** The 75 problems added on top of Blind 75 are only 12% Easy and 19% Hard. After that step, Easy falls from 25% to 19% of the list, and Hard rises from 9% to 14%.

**NeetCode 250 added more easies than hards.** Of the 100 extra problems, 32 are Easy and 14 are Hard. Easy share climbs back to 24%, close to Blind 75, while Hard stays at 14%.

So: Blind 75 is comparatively light on hards. N150 is the step that adds interview-harder mediums and hards. N250 is the step that fills in more easies and extra mediums.

---

## Full lists by difficulty

```
List           Easy  Medium  Hard  Total  Easy %  Medium %  Hard %
-------------  ----  ------  ----  -----  ------  --------  ------
Blind 75         19      49     7     75   25.3%     65.3%    9.3%
NeetCode 150     28     101    21    150   18.7%     67.3%   14.0%
NeetCode 250     60     155    35    250   24.0%     62.0%   14.0%
```

NeetCode 250 matches the published split of 60 Easy · 155 Medium · 35 Hard.

---

## What each expansion added

```
Added layer              Easy  Medium  Hard  Total  Easy %  Medium %  Hard %
-----------------------  ----  ------  ----  -----  ------  --------  ------
Blind 75 (starting set)    19      49     7     75   25.3%     65.3%    9.3%
N150 additions              9      52    14     75   12.0%     69.3%   18.7%
N250 additions             32      54    14    100   32.0%     54.0%   14.0%
```

N150 and N250 each added **14 Hard** problems. N250 added **32 Easy** problems; N150 added only **9**.

---

## Additions by category

Category names follow NeetCode. Folder numbers in this repo are in `NeetCode250-All-Breakdown.md`.

### Blind 75

```
Category                  Easy  Medium  Hard  Total
------------------------  ----  ------  ----  -----
Arrays & Hashing             3       5     0      8
Two Pointers                 1       2     0      3
Sliding Window               1       2     1      4
Stack                        1       0     0      1
Binary Search                0       2     0      2
Linked List                  3       2     1      6
Trees                        4       5     2     11
Heap / Priority Queue        0       0     1      1
Backtracking                 0       2     0      2
Tries                        0       2     1      3
Graphs                       0       6     0      6
Advanced Graphs              0       0     1      1
1-D Dynamic Programming      1       9     0     10
2-D Dynamic Programming      0       2     0      2
Greedy                       0       2     0      2
Intervals                    1       4     0      5
Math & Geometry              0       3     0      3
Bit Manipulation             4       1     0      5
Total                       19      49     7     75
```

Blind 75 easies cluster in arrays, linked lists, trees, and bits. Most of the list is medium DP, graphs, and array problems.

### N150 additions (NeetCode 150 minus Blind 75)

```
Category                  Easy  Medium  Hard  Total
------------------------  ----  ------  ----  -----
Arrays & Hashing             0       1     0      1
Two Pointers                 0       1     1      2
Sliding Window               0       1     1      2
Stack                        0       4     1      5
Binary Search                1       3     1      5
Linked List                  0       4     1      5
Trees                        2       2     0      4
Heap / Priority Queue        2       4     0      6
Backtracking                 0       7     1      8
Tries                        0       0     0      0
Graphs                       0       6     1      7
Advanced Graphs              0       3     2      5
1-D Dynamic Programming      1       1     0      2
2-D Dynamic Programming      0       5     4      9
Greedy                       0       6     0      6
Intervals                    0       0     1      1
Math & Geometry              2       3     0      5
Bit Manipulation             1       1     0      2
Total                        9      52    14     75
```

This layer is mostly medium backtracking, graphs, greedy, stack, and 2-D DP. The hard additions are concentrated in 2-D DP and advanced graphs.

### N250 additions (NeetCode 250 minus NeetCode 150)

```
Category                  Easy  Medium  Hard  Total
------------------------  ----  ------  ----  -----
Arrays & Hashing             6       6     1     13
Two Pointers                 5       3     0      8
Sliding Window               1       2     0      3
Stack                        3       4     1      8
Binary Search                3       2     2      7
Linked List                  0       2     1      3
Trees                        3       5     0      8
Heap / Priority Queue        0       4     1      5
Backtracking                 1       4     2      7
Tries                        0       1     0      1
Graphs                       3       5     0      8
Advanced Graphs              0       1     3      4
1-D Dynamic Programming      1       3     1      5
2-D Dynamic Programming      0       5     0      5
Greedy                       1       4     1      6
Intervals                    0       0     1      1
Math & Geometry              4       1     0      5
Bit Manipulation             1       2     0      3
Total                       32      54    14    100
```

The extra easies land mainly in arrays, two pointers, math, stack, trees, binary search, and graphs. Extra hards land mainly in advanced graphs, binary search, and backtracking.

---

## NeetCode 250 by category

```
Category                  Easy  Medium  Hard  Total
------------------------  ----  ------  ----  -----
Arrays & Hashing             9      12     1     22
Two Pointers                 6       6     1     13
Sliding Window               2       5     2      9
Stack                        4       8     2     14
Binary Search                4       7     3     14
Linked List                  3       8     3     14
Trees                        9      12     2     23
Heap / Priority Queue        2       8     2     12
Backtracking                 1      13     3     17
Tries                        0       3     1      4
Graphs                       3      17     1     21
Advanced Graphs              0       4     6     10
1-D Dynamic Programming      3      13     1     17
2-D Dynamic Programming      0      12     4     16
Greedy                       1      12     1     14
Intervals                    1       4     2      7
Math & Geometry              6       7     0     13
Bit Manipulation             6       4     0     10
Total                       60     155    35    250
```

---

## Problems added at each layer

### N150 additions

**Easy (9):** Binary Search, Diameter of Binary Tree, Balanced Binary Tree, Kth Largest Element in a Stream, Last Stone Weight, Min Cost Climbing Stairs, Happy Number, Plus One, Single Number

**Medium (52):** Valid Sudoku, Two Sum II Input Array Is Sorted, Permutation in String, Min Stack, Evaluate Reverse Polish Notation, Daily Temperatures, Car Fleet, Search a 2D Matrix, Koko Eating Bananas, Time Based Key Value Store, Copy List With Random Pointer, Add Two Numbers, Find the Duplicate Number, LRU Cache, Binary Tree Right Side View, Count Good Nodes in Binary Tree, K Closest Points to Origin, Kth Largest Element in an Array, Task Scheduler, Design Twitter, Subsets, Combination Sum II, Permutations, Subsets II, Generate Parentheses, Palindrome Partitioning, Letter Combinations of a Phone Number, Max Area of Island, Walls and Gates, Rotting Oranges, Surrounded Regions, Course Schedule II, Redundant Connection, Network Delay Time, Min Cost to Connect All Points, Cheapest Flights Within K Stops, Partition Equal Subset Sum, Best Time to Buy and Sell Stock with Cooldown, Coin Change II, Target Sum, Interleaving String, Edit Distance, Jump Game II, Gas Station, Hand of Straights, Merge Triplets to Form Target Triplet, Partition Labels, Valid Parenthesis String, Pow(x, n), Multiply Strings, Detect Squares, Reverse Integer

**Hard (14):** Trapping Rain Water, Sliding Window Maximum, Largest Rectangle in Histogram, Median of Two Sorted Arrays, Reverse Nodes in K Group, N Queens, Word Ladder, Reconstruct Itinerary, Swim in Rising Water, Longest Increasing Path in a Matrix, Distinct Subsequences, Burst Balloons, Regular Expression Matching, Minimum Interval to Include Each Query

### N250 additions

**Easy (32):** Concatenation of Array, Longest Common Prefix, Remove Element, Majority Element, Design HashSet, Design HashMap, Reverse String, Valid Palindrome II, Merge Strings Alternately, Merge Sorted Array, Remove Duplicates From Sorted Array, Contains Duplicate II, Baseball Game, Implement Stack Using Queues, Implement Queue using Stacks, Search Insert Position, Guess Number Higher or Lower, Sqrt(x), Binary Tree Inorder Traversal, Binary Tree Preorder Traversal, Binary Tree Postorder Traversal, Sum of All Subsets XOR Total, Island Perimeter, Verifying an Alien Dictionary, Find the Town Judge, N-th Tribonacci Number, Lemonade Change, Excel Sheet Column Title, Greatest Common Divisor of Strings, Transpose Matrix, Roman to Integer, Add Binary

**Medium (54):** Sort an Array, Sort Colors, Range Sum Query 2D Immutable, Best Time to Buy and Sell Stock II, Majority Element II, Subarray Sum Equals K, 4Sum, Rotate Array, Boats to Save People, Minimum Size Subarray Sum, Find K Closest Elements, Asteroid Collision, Online Stock Span, Simplify Path, Decode String, Capacity to Ship Packages Within D Days, Search in Rotated Sorted Array II, Reverse Linked List II, Design Circular Queue, Insert into a Binary Search Tree, Delete Node in a BST, Construct Quad Tree, House Robber III, Delete Leaves With a Given Value, Single Threaded CPU, Reorganize String, Longest Happy String, Car Pooling, Combinations, Permutations II, Matchsticks to Square, Partition to K Equal Sum Subsets, Extra Characters in a String, Open the Lock, Course Schedule IV, Accounts Merge, Evaluate Division, Minimum Height Trees, Path with Minimum Effort, Combination Sum IV, Perfect Squares, Integer Break, Unique Paths II, Minimum Path Sum, Last Stone Weight II, Stone Game, Stone Game II, Maximum Sum Circular Subarray, Longest Turbulent Subarray, Jump Game VII, Dota2 Senate, Insert Greatest Common Divisors in Linked List, Bitwise AND of Numbers Range, Minimum Array End

**Hard (14):** First Missing Positive, Maximum Frequency Stack, Split Array Largest Sum, Find in Mountain Array, LFU Cache, IPO, N Queens II, Word Break II, Find Critical and Pseudo Critical Edges in Minimum Spanning Tree, Build a Matrix With Conditions, Greatest Common Divisor Traversal, Stone Game III, Candy, Meeting Rooms III

---

## Related

- [Blind75.md](Blind75.md) — Blind 75 study guide
- [NeetCode250-All-Breakdown.md](NeetCode250-All-Breakdown.md) — repo folder map for NeetCode 250
- Practice tags in `Blind75-Practice/**/_order.md`: `(B75)`, `(N150)`, `(N250)`, `(+)`
