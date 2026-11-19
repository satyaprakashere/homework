//go:build ignore

package main

import (
	"fmt"
	"simd"
)
	
// Clamp restricts every element of xs to [lo, hi] in place.
func Clamp(xs []float32, lo, hi float32) {
	loV := simd.BroadcastFloat32s(lo)
	hiV := simd.BroadcastFloat32s(hi)

	// Lane count depends on target hardware/width (e.g., 4 on NEON/wasm, up to 16 on AVX-512).
	lanes := loV.Len()

	i := 0
	for ; i+lanes <= len(xs); i += lanes {
		v := simd.LoadFloat32s(xs[i : i+lanes])
		v = v.Max(loV).Min(hiV)
		v.Store(xs[i : i+lanes])
	}

	// Handle any remaining tail elements cleanly.
	if i < len(xs) {
		v, _ := simd.LoadFloat32sPart(xs[i:])
		v = v.Max(loV).Min(hiV)
		v.StorePart(xs[i:])
	}
}

func main() {
	data := []float32{-2.5, 0.25, 1.5, 4.0, 0.8, -1.0, 2.2}
	Clamp(data, 0.0, 1.0)
	fmt.Println(data) // [0 0.25 1 1 0.8 0 1]
}