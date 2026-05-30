package com.example.data.mock

object MockDoubtData {
    val responses = mapOf(
        "sliding window" to "Sliding window works on contiguous subarrays because it relies on the ability to efficiently add one element and child elements as the window shifts. Non-contiguous selections break this contiguity property, forcing a recalculation that defeats the O(N) optimized time complexity.",
        "two pointers" to "Two pointers work best when the array is sorted or when you can traverse from outer boundaries towards the center to build pairs. The key insight is that moving pointers inward systematically eliminates impossible target combinations without redundant checks.",
        "recursion base case" to "The base case is the terminating condition that stops recursion — without it, the function calls itself indefinitely, leading to a StackOverflowError. Think of it as the smallest, most trivial subproblem whose answer is known directly.",
        "bfs traversal" to "BFS (Breadth-First Search) traverses the graph level by level, utilizing a Queue (FIFO). It guarantees the discovery of the shortest path in unweighted networks because it explores all nodes distance d away before exploring distance d+1.",
        "dfs traversal" to "DFS (Depth-First Search) goes deep along each branch before backtracking, utilizing a Stack (LIFO) or recursive call stack. This strategy is ideal for backtracking, detecting cycles, and finding topologic orders.",
        "dynamic programming" to "Dynamic Programming is recursion with memoization/tabulation. We use it when the main problem has overlapping subproblems and optimal substructure. This lets us solve each subproblem exactly once and cache its outcome.",
        "greedy algorithm" to "Greedy algorithms make the locally optimal choice at each step hoping to find a global optimum. This strategy works beautifully for problems satisfying the greedy-choice and optimal substructure properties, like Huffman coding.",
        "backtracking" to "Backtracking is an incremental DFS that builds candidate solutions step-by-step and 'backtracks' (undoes decisions) as soon as it determines that the current path cannot generate a valid solution.",
        "monotonic stack" to "A Monotonic Stack is a stack that maintains its elements in a strictly increasing or decreasing order. It is an extremely powerful tool for finding the 'next greater element' or 'next smaller element' in O(N).",
        "union find" to "Union Find (Disjoint Set Union) keeps track of partitioning elements into disjoint sets. It supports union and find operations in near-constant time, making it invaluable for cycle detection in Kruskal's algorithm."
    )

    val proactiveBanners = listOf(
        "Most students confuse the window shrink condition in variable-size sliding window — remember: shrink when the constraint is violated, not before.",
        "In two pointers, the sorted array assumption is often implicit — always check if the problem guarantees sorted input or if you need to sort first.",
        "DFS and BFS both visit all nodes — the difference is the ORDER. DFS goes deep first (stack), BFS goes wide first (queue).",
        "When writing recursion, always define the base cases first to construct a safe terminating state before diving into transitions."
    )
}
