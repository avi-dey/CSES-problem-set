# CSES Introductory Problems → LeetCode Equivalents

**Match quality**
- ✅ Exact or near-identical problem
- 🟡 Same core idea or technique, different framing
- 🔴 No real LeetCode equivalent (closest related problems listed)

(P) = LeetCode Premium

| # | CSES Problem | Match | LeetCode Equivalent(s) | Core Idea |
|---|--------------|-------|------------------------|-----------|
| 1 | [Weird Algorithm](https://cses.fi/problemset/task/1068) | 🟡 | [1387. Sort Integers by The Power Value](https://leetcode.com/problems/sort-integers-by-the-power-value/) | Simulate Collatz; use `long` |
| 2 | [Missing Number](https://cses.fi/problemset/task/1083) | ✅ | [268. Missing Number](https://leetcode.com/problems/missing-number/) | Sum formula or XOR |
| 3 | [Repetitions](https://cses.fi/problemset/task/1069) | ✅ | [1446. Consecutive Characters](https://leetcode.com/problems/consecutive-characters/), [485. Max Consecutive Ones](https://leetcode.com/problems/max-consecutive-ones/) | Longest run |
| 4 | [Increasing Array](https://cses.fi/problemset/task/1094) | ✅ | [1827. Minimum Operations to Make the Array Increasing](https://leetcode.com/problems/minimum-operations-to-make-the-array-increasing/) | Greedy, raise each element to previous max |
| 5 | [Permutations](https://cses.fi/problemset/task/1070) | 🟡 | [1968. Array With Elements Not Equal to Average of Neighbors](https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/), [667. Beautiful Arrangement II](https://leetcode.com/problems/beautiful-arrangement-ii/) | Constructive: evens then odds |
| 6 | [Number Spiral](https://cses.fi/problemset/task/1071) | 🟡 | [54. Spiral Matrix](https://leetcode.com/problems/spiral-matrix/), [59. Spiral Matrix II](https://leetcode.com/problems/spiral-matrix-ii/) | Pattern/math for O(1) lookup |
| 7 | [Two Knights](https://cses.fi/problemset/task/1072) | 🟡 | [688. Knight Probability in Chessboard](https://leetcode.com/problems/knight-probability-in-chessboard/) | Combinatorics: total pairs − attacking pairs |
| 8 | [Two Sets](https://cses.fi/problemset/task/1092) | 🟡 | [416. Partition Equal Subset Sum](https://leetcode.com/problems/partition-equal-subset-sum/), [698. Partition to K Equal Sum Subsets](https://leetcode.com/problems/partition-to-k-equal-sum-subsets/) | Equal-sum partition (greedy for 1..n) |
| 9 | [Bit Strings](https://cses.fi/problemset/task/1617) | 🟡 | [50. Pow(x, n)](https://leetcode.com/problems/powx-n/), [1922. Count Good Numbers](https://leetcode.com/problems/count-good-numbers/) | Fast modular exponentiation |
| 10 | [Trailing Zeros](https://cses.fi/problemset/task/1618) | ✅ | [172. Factorial Trailing Zeroes](https://leetcode.com/problems/factorial-trailing-zeroes/) | Count factors of 5 |
| 11 | [Coin Piles](https://cses.fi/problemset/task/1754) | 🟡 | [1753. Maximum Score From Removing Stones](https://leetcode.com/problems/maximum-score-from-removing-stones/) | Math conditions on two piles |
| 12 | [Palindrome Reorder](https://cses.fi/problemset/task/1755) | 🟡 | [267. Palindrome Permutation II (P)](https://leetcode.com/problems/palindrome-permutation-ii/), [266. Palindrome Permutation (P)](https://leetcode.com/problems/palindrome-permutation/), [409. Longest Palindrome](https://leetcode.com/problems/longest-palindrome/) | Frequency count, at most one odd |
| 13 | [Gray Code](https://cses.fi/problemset/task/2205) | ✅ | [89. Gray Code](https://leetcode.com/problems/gray-code/) | `i ^ (i >> 1)` or reflect |
| 14 | [Tower of Hanoi](https://cses.fi/problemset/task/2165) | ✅ | [Hanota LCCI (leetcode.cn)](https://leetcode.cn/problems/hanota-lcci/) | Recursion, 2ⁿ − 1 moves (no problem on leetcode.com) |
| 15 | [Creating Strings](https://cses.fi/problemset/task/1622) | ✅ | [47. Permutations II](https://leetcode.com/problems/permutations-ii/) | Distinct permutations with duplicates |
| 16 | [Apple Division](https://cses.fi/problemset/task/1623) | ✅ | [1049. Last Stone Weight II](https://leetcode.com/problems/last-stone-weight-ii/), [2035. Partition Array Into Two Arrays to Minimize Sum Difference](https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/) | Subset-sum, minimize difference (n ≤ 20 → bitmask/recursion) |
| 17 | [Chessboard and Queens](https://cses.fi/problemset/task/1624) | ✅ | [51. N-Queens](https://leetcode.com/problems/n-queens/), [52. N-Queens II](https://leetcode.com/problems/n-queens-ii/) | Backtracking with blocked squares |
| 18 | [Raab Game I](https://cses.fi/problemset/task/3399) | 🔴 | None. Related: [1823. Find the Winner of the Circular Game](https://leetcode.com/problems/find-the-winner-of-the-circular-game/) | Constructive; case analysis on scores |
| 19 | [Mex Grid Construction](https://cses.fi/problemset/task/3419) | 🔴 | None. Related: [2661. First Completely Painted Row or Column](https://leetcode.com/problems/first-completely-painted-row-or-column/) | Constructive; grid cell = mex of row/column prefix |
| 20 | [Knight Moves Grid](https://cses.fi/problemset/task/3217) | ✅ | [1197. Minimum Knight Moves (P)](https://leetcode.com/problems/minimum-knight-moves/), [688. Knight Probability in Chessboard](https://leetcode.com/problems/knight-probability-in-chessboard/) | BFS on a grid with knight moves |
| 21 | [Grid Coloring I](https://cses.fi/problemset/task/3311) | 🟡 | [1411. Number of Ways to Paint N × 3 Grid](https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/), [785. Is Graph Bipartite?](https://leetcode.com/problems/is-graph-bipartite/) | Greedy: pick a letter different from neighbours |
| 22 | [Digit Queries](https://cses.fi/problemset/task/2431) | ✅ | [400. Nth Digit](https://leetcode.com/problems/nth-digit/) | Skip blocks of 1-, 2-, 3-digit numbers |
| 23 | [String Reorder](https://cses.fi/problemset/task/1743) | 🟡 | [767. Reorganize String](https://leetcode.com/problems/reorganize-string/), [1054. Distant Barcodes](https://leetcode.com/problems/distant-barcodes/) | Greedy / heap; CSES also wants lexicographically smallest |
| 24 | [Grid Paths](https://cses.fi/problemset/task/1625) | 🟡 | [980. Unique Paths III](https://leetcode.com/problems/unique-paths-iii/), [79. Word Search](https://leetcode.com/problems/word-search/) | Backtracking with pruning (visited grid) |

## Notes

- CSES adds problems over time, so check the [Introductory Problems page](https://cses.fi/problemset/) for any newer ones. Problems 18 and 19 and similar newer additions rarely have LeetCode counterparts.
- Links are written from memory of LeetCode's slug format. If one 404s, search by problem number.
- Premium problems are marked (P). On those, the free alternative listed alongside is the better substitute.
- Almost every CSES problem expects `long` (64-bit) arithmetic, and several need `% 1_000_000_007`. LeetCode often hides this, so practice it deliberately.
