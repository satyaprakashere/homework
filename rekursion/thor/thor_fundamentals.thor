// =============================================================================
// Thor Dialect: Fundamentals, Records & Kurt Gödel Tail Recursion
// File: thor/thor_fundamentals.thor
// Odin/Go-inspired data-oriented systems dialect with explicit types.
// =============================================================================

addValues :: func(firstValue, secondValue: i32) -> i32 {
    return firstValue + secondValue
}

// 1. Contiguous Record Layout (Data-Oriented Programming)
Vector2D :: record {
    horizontal, vertical: f32
}

// 2. Kurt Gödel Primitive Tail Recursion via recur & unless
fibonacciStep :: func(currentTerm, nextTerm, remainingSteps: i32) -> i32 {
    return recur(nextTerm, currentTerm + nextTerm, remainingSteps - 1) unless remainingSteps < 1 then currentTerm
}

// 3. Local Scoping via where
squaredHypotenuse :: func(deltaHorizontal, deltaVertical: i32) -> i32 {
    horizontalSquare + verticalSquare where {
        horizontalSquare = deltaHorizontal * deltaHorizontal
        verticalSquare = deltaVertical * deltaVertical
    }
}

totalSum = addValues(15, 27)
tenthFibonacci = fibonacciStep(0, 1, 10)
hypotSquared = squaredHypotenuse(3, 4)

println("=== Thor Dialect Fundamentals ===")
println("addValues(15, 27):")
println(totalSum)
println("Fibonacci(10):")
println(tenthFibonacci)
println("Squared Hypotenuse(3, 4):")
println(hypotSquared)
