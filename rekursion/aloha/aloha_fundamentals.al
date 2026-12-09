// =============================================================================
// Aloha Dialect: Fundamentals & Structs
// File: aloha/aloha_fundamentals.al
// Rust-inspired systems dialect without lifetime annotation friction.
// =============================================================================

pub struct CartesianPoint {
    pub horizontalAxis: f64,
    pub verticalAxis: f64,
}

pub fn translatePoint(originPoint: &CartesianPoint, deltaVector: &CartesianPoint) -> CartesianPoint {
    CartesianPoint {
        horizontalAxis: originPoint.horizontalAxis + deltaVector.horizontalAxis,
        verticalAxis: originPoint.verticalAxis + deltaVector.verticalAxis,
    }
}

pub fn dotProduct(firstVector: &CartesianPoint, secondVector: &CartesianPoint) -> f64 {
    (firstVector.horizontalAxis * secondVector.horizontalAxis)
        + (firstVector.verticalAxis * secondVector.verticalAxis)
}

fn main() {
    let basePoint = CartesianPoint { horizontalAxis: 12.0, verticalAxis: 18.0 };
    let offsetVector = CartesianPoint { horizontalAxis: 4.0, verticalAxis: 7.0 };
    let movedPoint = translatePoint(&basePoint, &offsetVector);
    let innerProduct = dotProduct(&basePoint, &offsetVector);

    println!("=== Aloha Fundamentals ===");
    println!("Base Point:   ({}, {})", basePoint.horizontalAxis, basePoint.verticalAxis);
    println!("Moved Point:  ({}, {})", movedPoint.horizontalAxis, movedPoint.verticalAxis);
    println!("Dot Product:  {}", innerProduct);
}
