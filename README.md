How Circular Indexing Works
​The queue keeps a front index and size (number of packets). It uses modulo (% capacity) to wrap around back to index 0 when it reaches the end of the array. This reuses empty spaces after dequeue() without moving other packets.
​Why Expansion Keeps FIFO Order
​When the queue is full, expandCapacity() makes a new array twice as big. It copies packets in arrival order using (front + i) % oldCapacity into newArray[i], then sets front = 0. That keeps the oldest packet first, even if the old array had wrapped around
