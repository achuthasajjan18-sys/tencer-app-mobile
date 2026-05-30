package com.example.data.mock

import com.example.domain.model.Difficulty
import com.example.domain.model.FlashCardModel

object MockFlashCardData {
    val cards = listOf(
        FlashCardModel(
            id = "slidingWindow",
            patternName = "Sliding Window",
            category = "Arrays",
            difficulty = Difficulty.MEDIUM,
            explanation = "Maintains a dynamic window of elements over an array or string to track contiguous subsegments under a constraint.",
            recognitionSignals = listOf(
                "Problem asks for subarray/substring of size K",
                "Contiguity is required",
                "Optimize min/max over a range"
            ),
            realWorldAnalogy = "Like a camera panning across a scene — the frame always shows a fixed-width slice of the full picture.",
            exampleProblem = "Maximum Sum Subarray of Size K"
        ),
        FlashCardModel(
            id = "twoPointers",
            patternName = "Two Pointers",
            category = "Arrays",
            difficulty = Difficulty.EASY,
            explanation = "Uses two reference pointers moving in tandem or opposite directions to search pairs or partition elements in linear time.",
            recognitionSignals = listOf(
                "Sorted array or list input",
                "Needs to find a pair/triplet meeting a target",
                "In-place array manipulation needed"
            ),
            realWorldAnalogy = "Like two investigators searching the same street: one starts at the beginning, the other at the end, meeting in the middle.",
            exampleProblem = "Two Sum II (Sorted Array)"
        ),
        FlashCardModel(
            id = "fastSlowPointers",
            patternName = "Fast & Slow Pointers",
            category = "Linked Lists",
            difficulty = Difficulty.EASY,
            explanation = "Uses two pointers moving at different speeds (usually 1 step and 2 steps) to detect cycles or find middles in lists.",
            recognitionSignals = listOf(
                "Cyclic structures expected (linked lists, arrays)",
                "Need middle element of a list link",
                "Cycle detection without extra memory"
            ),
            realWorldAnalogy = "Like two runners on a circular track. The faster runner will inevitably lap the slower runner from behind.",
            exampleProblem = "Linked List Cycle"
        ),
        FlashCardModel(
            id = "bfsTraversal",
            patternName = "BFS Traversal",
            category = "Graphs",
            difficulty = Difficulty.MEDIUM,
            explanation = "Explores vertices layer by layer from a starting node, typical for shorest path problems on unweighted graphs.",
            recognitionSignals = listOf(
                "Find shortest path in unweighted graph/grid",
                "Level-order traversal of trees",
                "Minimum steps or minimum cost to state"
            ),
            realWorldAnalogy = "Like ripple effects in water: a pebble hits a point, and waves expand outward uniformly, reaching closer items first.",
            exampleProblem = "Binary Tree Level Order Traversal"
        ),
        FlashCardModel(
            id = "dfsTraversal",
            patternName = "DFS Traversal",
            category = "Graphs",
            difficulty = Difficulty.MEDIUM,
            explanation = "Explores a path as deeply as possible along each branch before backtracking, useful for combinations and paths.",
            recognitionSignals = listOf(
                "Need to explore all configurations or paths",
                "Topological sorting / Cycle check",
                "Recursive decision-making structures"
            ),
            realWorldAnalogy = "Like solving a maze: you walk forward until you hit a wall, then back up to the last fork to try another path.",
            exampleProblem = "Path Sum II"
        ),
        FlashCardModel(
            id = "dynamicProgramming",
            patternName = "Dynamic Programming",
            category = "Dynamic Programming",
            difficulty = Difficulty.HARD,
            explanation = "Overlapping subproblems are solved once and cached (memoized or bottom-up) to optimize step count/cost relations.",
            recognitionSignals = listOf(
                "Problem asks for count of configurations",
                "Optimization problem displaying overlapping sub-cases",
                "Decisions on take / don't take element"
            ),
            realWorldAnalogy = "Like writing down 1+1+1+1+1 on a piece of paper, adding another '1', and knowing the answer is 6 without re-counting.",
            exampleProblem = "0/1 Knapsack Problem"
        ),
        FlashCardModel(
            id = "greedyAlgorithm",
            patternName = "Greedy Algorithm",
            category = "Arrays",
            difficulty = Difficulty.MEDIUM,
            explanation = "Makes the locally optimal choice at each stage with the hope of finding a global optimum.",
            recognitionSignals = listOf(
                "Substructures exhibit greedy choice property",
                "Sorting elements by scale/ratio solves subsegments",
                "Scheduling or partition optimization"
            ),
            realWorldAnalogy = "Like choosing coins to make change: you always take the largest denomination coin possible first, then the next.",
            exampleProblem = "Gas Station"
        ),
        FlashCardModel(
            id = "backtracking",
            patternName = "Backtracking",
            category = "Recusion",
            difficulty = Difficulty.HARD,
            explanation = "Systematically searches for solutions among all candidates, abandoning a candidate as soon as it cannot be valid.",
            recognitionSignals = listOf(
                "Generate all combinations, permutations, or subsets",
                "Constraint satisfaction (Sudoku, N-Queens)",
                "Search space is small but complex"
            ),
            realWorldAnalogy = "Like trying on clothes in a changing room: you try an outfit, check the mirror, and if it doesn't fit, you reject it.",
            exampleProblem = "Subsets"
        ),
        FlashCardModel(
            id = "monotonicStack",
            patternName = "Monotonic Stack",
            category = "Stack",
            difficulty = Difficulty.HARD,
            explanation = "Maintains elements in a stack in strictly increasing or decreasing order to solve range/queries in linear time.",
            recognitionSignals = listOf(
                "Find next greater or next smaller element",
                "Requires sliding window index lookup",
                "Analyze peaks or contiguous heights"
            ),
            realWorldAnalogy = "Like people standing in a line; taller people block the view of shorter people behind them.",
            exampleProblem = "Next Greater Element"
        ),
        FlashCardModel(
            id = "unionFind",
            patternName = "Union Find",
            category = "Graphs",
            difficulty = Difficulty.MEDIUM,
            explanation = "Manages a partition of elements into disjoint, friendly connected subsets supporting fast merges and lookups.",
            recognitionSignals = listOf(
                "Disjoint, disjoint sets of connections",
                "Dynamic connectivity in a graph",
                "Graph cycle detection in Kruskal's"
            ),
            realWorldAnalogy = "Like merging kingdoms together: when two tribes become allies, one chief yields sovereignty to the other.",
            exampleProblem = "Number of Provinces"
        )
    )
}
