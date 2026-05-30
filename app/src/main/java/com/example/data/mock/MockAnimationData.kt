package com.example.data.mock

import com.example.domain.model.AnimationFrame
import com.example.domain.model.AnimationPatternModel
import com.example.domain.model.AnimationType

object MockAnimationData {
    val patterns = listOf(
        AnimationPatternModel(
            id = "slidingWindow",
            name = "Sliding Window",
            category = "Arrays",
            description = "Track contiguous subsegment sums of size K over an array of integers.",
            durationSeconds = 45,
            animationType = AnimationType.ARRAY_CANVAS,
            frames = listOf(
                AnimationFrame(
                    frameNumber = 0,
                    description = "Initialize window of size K=3. Add elements at indices 0, 1, 2.",
                    variables = mapOf("K" to 3, "left" to 0, "right" to 2, "currSum" to 14, "maxSum" to 14),
                    highlightedIndices = listOf(0, 1, 2),
                    leftPointer = 0,
                    rightPointer = 2
                ),
                AnimationFrame(
                    frameNumber = 1,
                    description = "Right pointer slides to index 3. Add 4 (new element) and subtract 2 (index 0).",
                    variables = mapOf("K" to 3, "left" to 1, "right" to 3, "currSum" to 16, "maxSum" to 16),
                    highlightedIndices = listOf(1, 2, 3),
                    leftPointer = 1,
                    rightPointer = 3
                ),
                AnimationFrame(
                    frameNumber = 2,
                    description = "Right pointer slides to index 4. Add 9 and subtract 5 (index 1).",
                    variables = mapOf("K" to 3, "left" to 2, "right" to 4, "currSum" to 20, "maxSum" to 20),
                    highlightedIndices = listOf(2, 3, 4),
                    leftPointer = 2,
                    rightPointer = 4
                ),
                AnimationFrame(
                    frameNumber = 3,
                    description = "Right pointer slides to index 5. Add 1 and subtract 7 (index 2).",
                    variables = mapOf("K" to 3, "left" to 3, "right" to 5, "currSum" to 14, "maxSum" to 20),
                    highlightedIndices = listOf(3, 4, 5),
                    leftPointer = 3,
                    rightPointer = 5
                ),
                AnimationFrame(
                    frameNumber = 4,
                    description = "Right pointer slides to index 6. Add 3 and subtract 4 (index 3).",
                    variables = mapOf("K" to 3, "left" to 4, "right" to 6, "currSum" to 13, "maxSum" to 20),
                    highlightedIndices = listOf(4, 5, 6),
                    leftPointer = 4,
                    rightPointer = 6
                ),
                AnimationFrame(
                    frameNumber = 5,
                    description = "Right pointer slides to index 7. Add 15 and subtract 9 (index 4).",
                    variables = mapOf("K" to 3, "left" to 5, "right" to 7, "currSum" to 19, "maxSum" to 20),
                    highlightedIndices = listOf(5, 6, 7),
                    leftPointer = 5,
                    rightPointer = 7
                ),
                AnimationFrame(
                    frameNumber = 6,
                    description = "Right pointer slides to index 8. Add 2 and subtract 1 (index 5).",
                    variables = mapOf("K" to 3, "left" to 6, "right" to 8, "currSum" to 20, "maxSum" to 20),
                    highlightedIndices = listOf(6, 7, 8),
                    leftPointer = 6,
                    rightPointer = 8
                ),
                AnimationFrame(
                    frameNumber = 7,
                    description = "Right pointer slides to index 9. Add 8 and subtract 3 (index 6).",
                    variables = mapOf("K" to 3, "left" to 7, "right" to 9, "currSum" to 25, "maxSum" to 25),
                    highlightedIndices = listOf(7, 8, 9),
                    leftPointer = 7,
                    rightPointer = 9
                ),
                AnimationFrame(
                    frameNumber = 8,
                    description = "Maximum window sum found! Current window sum is 25.",
                    variables = mapOf("K" to 3, "left" to 7, "right" to 9, "currSum" to 25, "maxSum" to 25),
                    highlightedIndices = listOf(7, 8, 9),
                    leftPointer = 7,
                    rightPointer = 9
                ),
                AnimationFrame(
                    frameNumber = 9,
                    description = "Algorithm terminates successfully. Max sum of size K=3 is 25.",
                    variables = mapOf("K" to 3, "left" to 7, "right" to 9, "currSum" to 25, "maxSum" to 25),
                    highlightedIndices = listOf(7, 8, 9),
                    leftPointer = 7,
                    rightPointer = 9
                )
            )
        ),
        AnimationPatternModel(
            id = "twoPointers",
            name = "Two Pointers",
            category = "Arrays",
            description = "Find a pair of elements in a sorted array that sum up to target = 17.",
            durationSeconds = 30,
            animationType = AnimationType.ARRAY_CANVAS,
            frames = listOf(
                AnimationFrame(
                    frameNumber = 0,
                    description = "Pointers start at outermost bounds: index 0 (left=2) and index 8 (right=20).",
                    variables = mapOf("Target" to 17, "left" to 0, "right" to 8, "currSum" to 22, "comparison" to "22 > 17 (move right pointer left)"),
                    leftPointer = 0,
                    rightPointer = 8
                ),
                AnimationFrame(
                    frameNumber = 1,
                    description = "Sum decreases. left=0 (val=2), right=7 (val=15).",
                    variables = mapOf("Target" to 17, "left" to 0, "right" to 7, "currSum" to 17, "comparison" to "17 == 17 (Match Found!)"),
                    leftPointer = 0,
                    rightPointer = 7
                ),
                AnimationFrame(
                    frameNumber = 2,
                    description = "Pair found successfully! Indices: [0, 7]. Values: 2 + 15 = 17.",
                    variables = mapOf("Target" to 17, "left" to 0, "right" to 7, "currSum" to 17, "result" to "Success"),
                    highlightedIndices = listOf(0, 7),
                    leftPointer = 0,
                    rightPointer = 7
                ),
                AnimationFrame(
                    frameNumber = 3,
                    description = "Continue searching to find any additional matching pairs. left -> index 1.",
                    variables = mapOf("Target" to 17, "left" to 1, "right" to 6, "currSum" to 16, "comparison" to "16 < 17 (move left pointer right)"),
                    leftPointer = 1,
                    rightPointer = 6
                ),
                AnimationFrame(
                    frameNumber = 4,
                    description = "Sum too small. left -> index 2 (val=5) and right=6 (val=12).",
                    variables = mapOf("Target" to 17, "left" to 2, "right" to 6, "currSum" to 17, "comparison" to "17 == 17 (Match Found!)"),
                    leftPointer = 2,
                    rightPointer = 6
                ),
                AnimationFrame(
                    frameNumber = 5,
                    description = "Second pair found successfully! Indices: [2, 6]. Values: 5 + 12 = 17.",
                    variables = mapOf("Target" to 17, "left" to 2, "right" to 6, "currSum" to 17, "result" to "Success"),
                    highlightedIndices = listOf(2, 6),
                    leftPointer = 2,
                    rightPointer = 6
                ),
                AnimationFrame(
                    frameNumber = 6,
                    description = "Keep surveying: move left pointer. left=3 (val=7), right=5 (val=9).",
                    variables = mapOf("Target" to 17, "left" to 3, "right" to 5, "currSum" to 16, "comparison" to "16 < 17 (move left pointer)"),
                    leftPointer = 3,
                    rightPointer = 5
                ),
                AnimationFrame(
                    frameNumber = 7,
                    description = "Pointers cross each other (left >= right). Search completed.",
                    variables = mapOf("Target" to 17, "left" to 4, "right" to 4, "pairs" to 2, "status" to "Done"),
                    leftPointer = 4,
                    rightPointer = 4
                )
            )
        ),
        AnimationPatternModel(
            id = "bfsTraversal",
            name = "BFS Graph Traversal",
            category = "Graphs",
            description = "Traverse a binary tree / graph layer by layer, starting from root Node 1.",
            durationSeconds = 40,
            animationType = AnimationType.LOTTIE_GRAPH,
            frames = listOf(
                AnimationFrame(
                    frameNumber = 0,
                    description = "Enqueue root node 1 to the empty queue. Mark Node 1 as visited.",
                    variables = mapOf("Root" to 1, "Queue" to "[1]", "Visited" to "[1]", "Current" to "None")
                ),
                AnimationFrame(
                    frameNumber = 1,
                    description = "Dequeue Node 1. Explore neighbors: Node 2 and Node 3. Enqueue both.",
                    variables = mapOf("Queue" to "[2, 3]", "Visited" to "[1, 2, 3]", "Current" to "1")
                ),
                AnimationFrame(
                    frameNumber = 2,
                    description = "Dequeue Node 2. Check its neighbors: Node 4 and Node 5. Both are unvisited. Enqueue both.",
                    variables = mapOf("Queue" to "[3, 4, 5]", "Visited" to "[1, 2, 3, 4, 5]", "Current" to "2")
                ),
                AnimationFrame(
                    frameNumber = 3,
                    description = "Dequeue Node 3 from the front. Its checkable neighbor Node 6 is enqueued.",
                    variables = mapOf("Queue" to "[4, 5, 6]", "Visited" to "[1...6]", "Current" to "3")
                ),
                AnimationFrame(
                    frameNumber = 4,
                    description = "Dequeue Node 4. Node 4 has no unvisited neighbors. Backtrack/continue.",
                    variables = mapOf("Queue" to "[5, 6]", "Visited" to "[1...6]", "Current" to "4")
                ),
                AnimationFrame(
                    frameNumber = 5,
                    description = "Dequeue Node 5. Node 5 has no unvisited neighbors.",
                    variables = mapOf("Queue" to "[6]", "Visited" to "[1...6]", "Current" to "5")
                ),
                AnimationFrame(
                    frameNumber = 6,
                    description = "Dequeue Node 6. All vertices of BFS queue visited.",
                    variables = mapOf("Queue" to "[]", "Visited" to "[1...6]", "Current" to "6")
                ),
                AnimationFrame(
                    frameNumber = 7,
                    description = "All layer nodes parsed. BFS Traversal complete: [1, 2, 3, 4, 5, 6].",
                    variables = mapOf("Queue" to "[]", "Visited" to "[1, 2, 3, 4, 5, 6]", "Finished" to true)
                )
            )
        )
    )
}
