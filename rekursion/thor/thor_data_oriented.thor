// =============================================================================
// Thor Dialect: Data-Oriented Pipelines & Contiguous Arrays
// File: thor/thor_data_oriented.thor
// Demonstrates array literals, pure transforms, and where-scoped math.
// =============================================================================

scaleFactor :: func(inputValue, multiplier: i32) -> i32 {
    return inputValue * multiplier
}

shiftOffset :: func(inputValue, offsetAmount: i32) -> i32 {
    return inputValue + offsetAmount
}

// Pure pipeline transformation
transformedMetric = 12 |> scaleFactor(3) |> shiftOffset(6)

// Contiguous array of sample measurements
sampleMeasurements = [10, 20, 30, 40, 50]

computeEnergy :: func(massValue, velocityValue: i32) -> i32 {
    (massValue * velocitySquared) / 2 where {
        velocitySquared = velocityValue * velocityValue
    }
}

kineticEnergy = computeEnergy(4, 5)

println("=== Thor Data-Oriented Showcase ===")
println("Pipeline (12 |> scaleFactor(3) |> shiftOffset(6)):")
println(transformedMetric)
println("Kinetic Energy (mass=4, velocity=5):")
println(kineticEnergy)
println("Measurements:")
println(sampleMeasurements)
