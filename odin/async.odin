package main

import "core:fmt"
import "core:nbio"
import "core:time"
import "base:runtime"

main :: proc() {
	err := nbio.acquire_thread_event_loop()
	assert(err == nil)
	defer nbio.release_thread_event_loop()

	nbio.timeout(time.Second, proc(_: ^nbio.Operation) {
		fmt.println("Hello after 1 second!")
	})

	fmt.println("Hello from main")
	err = nbio.run()
	assert(err == nil)
	fmt.println("second Hello from Main fn")

	loop(proc "preserve/none" () {
		context = runtime.default_context()
		fmt.println("Hello from this frame")
	}, 16*time.Millisecond)
}

loop :: proc "preserve/none" (fn: proc "preserve/none" (), wait: time.Duration) {
	fn()
	time.sleep(wait)
	#must_tail loop(fn, wait)
}
