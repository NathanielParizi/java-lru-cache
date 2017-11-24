# LRU cache in Java

A least recently used cache evicts the key that has gone longest without a successful read or write. The hash map locates each key's node. A doubly linked list keeps nodes in recency order, with the most recent at the front and the eviction candidate at the back.

- **Get:** A hit moves the node to the front and returns its integer value. A miss returns an empty OptionalInt and preserves the order.
- **Put:** Updating a key replaces its value and moves it to the front. Inserting a new key into a full cache evicts the last node from both the list and the map. A capacity of zero stores nothing.

## Example

With capacity two, insert keys 1 and 2, then read key 1. That read makes key 2 the least recently used. Inserting key 3 now evicts key 2, even though key 1 was inserted first.

## Big O complexity

Get takes **O(1) expected time** and put takes **O(1) expected amortized time**. The map locates nodes directly, and moving or removing a known node changes a fixed number of links. A cache of capacity C uses **O(C + 1) space**, including two permanent boundary nodes.

## Run

```sh
javac LruCache.java
java LruCache
```

Expected output

```text
10
false
30
```
