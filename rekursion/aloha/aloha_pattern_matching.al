// =============================================================================
// Aloha Dialect: Pattern Matching & Bounded Iteration
// File: aloha/aloha_pattern_matching.al
// Demonstrates enums, match expressions, and pure computation in Aloha.
// =============================================================================

pub enum CelestialBody {
    Surya,
    Chandra,
    Mangala,
}

pub fn orbitalPeriodDays(selectedBody: CelestialBody) -> i64 {
    match selectedBody {
        CelestialBody::Surya => 365,
        CelestialBody::Chandra => 27,
        CelestialBody::Mangala => 687,
    }
}

pub fn sumArithmeticSeries(upperBound: i64) -> i64 {
    let mut runningTotal: i64 = 0;
    let mut currentIndex: i64 = 1;
    while currentIndex <= upperBound {
        runningTotal = runningTotal + currentIndex;
        currentIndex = currentIndex + 1;
    }
    runningTotal
}

fn main() {
    let lunarDays = orbitalPeriodDays(CelestialBody::Chandra);
    let solarDays = orbitalPeriodDays(CelestialBody::Surya);
    let seriesSum = sumArithmeticSeries(10);

    println!("=== Aloha Pattern Matching ===");
    println!("Chandra sidereal period (days): {}", lunarDays);
    println!("Surya tropical period (days):   {}", solarDays);
    println!("Sum 1..10:                      {}", seriesSum);
}
