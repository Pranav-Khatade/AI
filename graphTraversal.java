import java.util.*;

public class graphTraversal{
	
	static void dfs(int[][] graph, int start){
	boolean[] visited = new boolean[graph.length];
	Queue<Integer> queue = new LinkedList<>();

	queue.add(start);

	while(!queue.isEmpty()){
	int node = queue.poll();

	if(!visited[node]){
		System.out.print(node + " ");
		visited[node] = true;
	

	for (int neighbour = 0; neighbour < graph.length; neighbour ++){
		if(graph[node][neighbour] == 1 && !visited[neighbour]){
			queue.add(neighbour);
		}
	}
	}
	}
	}


	static void bfs(int[][] graph, int start){
		boolean[] visited = new boolean[graph.length];
		Stack<Integer> stack = new Stack<>();

		stack.push(start);

		while(!stack.isEmpty()){
			int node = stack.pop();

			if (!visited[node]){
				System.out.print(node + " ");
				visited[node] = true;

			for(int neighbour = graph.length-1; neighbour >= 0; neighbour--){
				if(graph[node][neighbour] == 1 && !visited[neighbour]){
					stack.push(neighbour);
				}
			}
			}
		}
	}


	public static void main(String[] args){
		int[][] graph ={
			{0,1,1,0,0,0},
			{1,0,0,1,1,0},
			{1,0,0,0,0,1},
			{0,1,0,0,0,0},
			{0,1,0,0,0,1},
			{0,0,1,0,1,0}
		};
	
		System.out.println("DFS Traversal :");
		dfs(graph, 0);
		System.out.println("");
		System.out.println("BFS Traversal :");
		bfs(graph, 0);
	}


}

/*# Graph Traversal Using BFS and DFS

The given Java program performs graph traversal using two techniques: **Breadth First Search (BFS)** and **Depth First Search (DFS)**. A graph is a data structure consisting of **vertices (nodes)** and **edges (connections between nodes)**. In this program, the graph is represented using an **Adjacency Matrix**.

An adjacency matrix is a 2D array where:

```java
graph[i][j] = 1
```

means there is a connection between node `i` and node `j`, and

```java
graph[i][j] = 0
```

means there is no connection.

The graph used in the program is:

```java
int[][] graph ={
    {0,1,1,0,0,0},
    {1,0,0,1,1,0},
    {1,0,0,0,0,1},
    {0,1,0,0,0,0},
    {0,1,0,0,0,1},
    {0,0,1,0,1,0}
};
```

This graph can be represented as:

```text
0 ---- 1 ---- 3
|      |
|      |
2      4
 \    /
   5
```

---

# Important Note

The function names in the program are interchanged.

* `dfs()` actually performs **BFS** because it uses a **Queue**
* `bfs()` actually performs **DFS** because it uses a **Stack**

---

# Breadth First Search (BFS)

Breadth First Search visits nodes **level by level**. It first visits the starting node, then all its neighbors, then the neighbors of those neighbors.

BFS uses a **Queue** which follows the FIFO principle:

```text
FIFO = First In First Out
```

In the program, the `dfs()` function performs BFS because it uses:

```java
Queue<Integer> queue = new LinkedList<>();
```

---

# Working of BFS Function (`dfs()`)

## Step 1: Create Visited Array

```java
boolean[] visited = new boolean[graph.length];
```

This array stores whether a node has been visited or not.

Initially:

```text
[F F F F F F]
```

---

## Step 2: Create Queue

```java
Queue<Integer> queue = new LinkedList<>();
```

The queue stores nodes for traversal.

---

## Step 3: Add Starting Node

```java
queue.add(start);
```

If start = 0:

```text
Queue = [0]
```

---

## Step 4: Traverse Until Queue Becomes Empty

```java
while(!queue.isEmpty())
```

The loop continues until all nodes are visited.

---

## Step 5: Remove Front Node

```java
int node = queue.poll();
```

---

## Step 6: Visit Node

```java
if(!visited[node])
```

If the node is not visited:

* Print the node
* Mark it as visited

---

## Step 7: Add Neighbors

```java
for (int neighbour = 0; neighbour < graph.length; neighbour++)
```

If a neighbor is connected and not visited:

```java
queue.add(neighbour);
```

---

# Dry Run of BFS (`dfs()` Function)

Starting Node = 0

---

## Initial State

```text
Visited = [F F F F F F]
Queue   = [0]
Output  =
```

---

## Iteration 1

Remove `0`

Visit `0`

```text
Output = 0
Visited = [T F F F F F]
```

Neighbors of 0:

* 1
* 2

```text
Queue = [1, 2]
```

---

## Iteration 2

Remove `1`

Visit `1`

```text
Output = 0 1
Visited = [T T F F F F]
```

Neighbors:

* 3
* 4

```text
Queue = [2, 3, 4]
```

---

## Iteration 3

Remove `2`

Visit `2`

```text
Output = 0 1 2
Visited = [T T T F F F]
```

Neighbor:

* 5

```text
Queue = [3, 4, 5]
```

---

## Iteration 4

Remove `3`

Visit `3`

```text
Output = 0 1 2 3
Queue = [4, 5]
```

---

## Iteration 5

Remove `4`

Visit `4`

```text
Output = 0 1 2 3 4
Queue = [5]
```

---

## Iteration 6

Remove `5`

Visit `5`

```text
Output = 0 1 2 3 4 5
Queue = []
```

Traversal ends.

---

# Final BFS Output

```text
0 1 2 3 4 5
```

---

# Depth First Search (DFS)

Depth First Search explores nodes deeply before backtracking.

DFS uses a **Stack** which follows the LIFO principle:

```text
LIFO = Last In First Out
```

In the program, the `bfs()` function performs DFS because it uses:

```java
Stack<Integer> stack = new Stack<>();
```

---

# Working of DFS Function (`bfs()`)

## Step 1: Create Visited Array

```java
boolean[] visited = new boolean[graph.length];
```

---

## Step 2: Create Stack

```java
Stack<Integer> stack = new Stack<>();
```

---

## Step 3: Push Starting Node

```java
stack.push(start);
```

---

## Step 4: Traverse Until Stack Becomes Empty

```java
while(!stack.isEmpty())
```

---

## Step 5: Pop Top Node

```java
int node = stack.pop();
```

---

## Step 6: Visit Node

```java
visited[node] = true;
```

---

## Step 7: Push Neighbor Nodes

```java
for(int neighbour = graph.length-1; neighbour >= 0; neighbour--)
```

Neighbors are pushed in reverse order to maintain proper DFS order.

---

# Dry Run of DFS (`bfs()` Function)

Starting Node = 0

---

## Initial State

```text
Stack   = [0]
Visited = [F F F F F F]
```

---

## Iteration 1

Pop `0`

Visit `0`

```text
Output = 0
```

Push neighbors:

* 2
* 1

```text
Stack = [2,1]
```

---

## Iteration 2

Pop `1`

Visit `1`

```text
Output = 0 1
```

Push:

* 4
* 3

```text
Stack = [2,4,3]
```

---

## Iteration 3

Pop `3`

Visit `3`

```text
Output = 0 1 3
Stack = [2,4]
```

---

## Iteration 4

Pop `4`

Visit `4`

```text
Output = 0 1 3 4
```

Push:

* 5

```text
Stack = [2,5]
```

---

## Iteration 5

Pop `5`

Visit `5`

```text
Output = 0 1 3 4 5
```

Push:

* 2

```text
Stack = [2,2]
```

---

## Iteration 6

Pop `2`

Visit `2`

```text
Output = 0 1 3 4 5 2
```

Traversal ends.

---

# Final DFS Output

```text
0 1 3 4 5 2
```

---

# Time Complexity

Since the graph is represented using an adjacency matrix, every node checks all possible vertices.

Therefore:

Time\ Complexity=O(V^2)

Where:

* `V` = Number of vertices

---

# Space Complexity

Both BFS and DFS use:

* Visited array
* Queue or Stack

Hence:

Space\ Complexity=O(V)

---

# Final Conclusion

The program demonstrates graph traversal using BFS and DFS concepts. However, the function names are swapped:

```text
dfs() → actually BFS
bfs() → actually DFS
```

because:

* Queue is used for BFS
* Stack is used for DFS

The BFS traversal output is:

```text
0 1 2 3 4 5
```

The DFS traversal output is:

```text
0 1 3 4 5 2
```
