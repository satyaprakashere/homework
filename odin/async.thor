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

	loop(func() {}, 200*time.Millisecond)
}

loop :: proc "preserve/none" (fn: func(), wait: time.Duration) {
	fn()
	time.sleep(wait)
	
	context = runtime.default_context()
	fmt.println("Hello from the frame")
	#must_tail loop(fn, wait)
}
