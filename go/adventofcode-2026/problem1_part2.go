//go:build ignore
package main

import (
    "container/heap"
    "fmt"
    "bufio"
	"os"
	"strconv"
	"strings"
)

func main() {
    input, err := readNumbers("adventofcode_1_part2.txt"); if err != nil || len(input) < 1 {
        return
    }
    fmt.Println("length of input: ", len(input))

    iMap := make(map[int]*Item, len(input))

	pq := make(PriorityQueue, 0)
	heap.Init(&pq)

	task := &Item{value: input[0], priority: 1}
	heap.Push(&pq, task)
	iMap[input[0]] = task
	for i:=1; i < len(input); i++ {
	    if item, exists := iMap[input[i]]; exists {
    	    pq.updatePriority(item, item.priority + 1)
            // fmt.Println(item.value, ":", item.priority)
            continue
		}
		item := &Item{value: input[i], priority: 1}
 	    heap.Push(&pq, item)
		iMap[input[i]] = item
	}

	if pq.Len() > 2 {
	    var a, b, c int
		x, y, z := heap.Pop(&pq).(*Item), heap.Pop(&pq).(*Item), heap.Pop(&pq).(*Item)
		a, b, c = x.value, y.value, z.value
		fmt.Println(a, b, c, " : ", x.priority, y.priority, z.priority)

		fmt.Println(a*b*c)
	}

}

type Item struct {
	value    int
	priority int // Higher number = higher priority in this max-heap
	index    int
}

type PriorityQueue []*Item

func (pq PriorityQueue) Len() int { return len(pq) }

func (pq PriorityQueue) Less(i, j int) bool {
	return pq[i].priority > pq[j].priority
}

func (pq PriorityQueue) Swap(i, j int) {
	pq[i], pq[j] = pq[j], pq[i]
	pq[i].index = i
	pq[j].index = j
}

func (pq *PriorityQueue) Push(x any) {
	item := x.(*Item)
	item.index = len(*pq)
	*pq = append(*pq, item)
}

func (pq *PriorityQueue) Pop() any {
	old := *pq
	n := len(old)
	item := old[n-1]
	old[n-1] = nil // Avoid retaining pointer in backing array
	item.index = -1
	*pq = old[:n-1]
	return item
}

func (pq *PriorityQueue) updatePriority(item *Item, priority int) {
	item.priority = priority
	heap.Fix(pq, item.index)
}

func readNumbers(path string) ([]int, error) {
	f, err := os.Open(path); if err != nil {
		return nil, err
	}
	defer f.Close()

	var nums []int
	scanner := bufio.NewScanner(f)
	for scanner.Scan() {
		line := strings.TrimSpace(scanner.Text())
		if line == "" {
			continue
		}
		n, err := strconv.Atoi(line)
		if err != nil {
			return nil, fmt.Errorf("invalid number %q: %w", line, err)
		}
		nums = append(nums, n)
	}
	if err := scanner.Err(); err != nil {
		return nil, err
	}
	return nums, nil
}
