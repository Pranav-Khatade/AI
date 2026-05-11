import java.util.*;

class primsalgo{
	public int V;

	int minkey(int key[], boolean mstSet[]){
		int min = Integer.MAX_VALUE, minindex = -1;

		for (int v=0; v<V; v++){
			if(!mstSet[v] && key[v] < min){
				min = key[v];
				minindex = v;
			}
		}
		return minindex;
	}


	void printprims(int parent[], int graph[][]){
		System.out.println("Edge \tWeight");
		for (int i=1; i< V ; i++){
			System.out.println(parent[i] + "-" + i + "\t" + graph[i][parent[i]]);
		}
	}

	void primMST(int graph[][]){
		int parent[] = new int[V];
		int key[] = new int[V];
		boolean mstSet[] = new boolean[V];

		Arrays.fill(key,Integer.MAX_VALUE);
		key[0] = 0;
		parent[0] = -1;

		for(int count = 0; count < V-1; count ++){
			int u = minkey(key, mstSet);
			mstSet[u] = true;

			for (int v = 0; v< V; v++){
				if(graph[u][v] != 0 && !mstSet[v] && graph[u][v] < key[v]){
					parent[v] = u;
					key[v] = graph[u][v];
				}
			}
		}
	printprims (parent, graph);
	}

	public static void main(String[] args){
		primsalgo t = new primsalgo();
		t.V = 5;

		int graph[][] = {
			{0,2,0,6,0},
			{2,0,3,8,5},
			{0,3,0,0,7},
			{6,8,0,0,9},
			{0,5,7,9,0}
		};
		t.primMST(graph);
	}
}
/*# Prim’s Algorithm in Java

The given Java program implements **Prim’s Algorithm** to find the **Minimum Spanning Tree (MST)** of a weighted graph. A Minimum Spanning Tree is a subset of edges of a connected weighted graph that connects all vertices together with the minimum possible total edge weight and without forming any cycle.

Prim’s Algorithm is a **greedy algorithm** because at every step it selects the edge with the minimum weight.

---

# Concept of Minimum Spanning Tree (MST)

A spanning tree:

* Connects all vertices
* Contains exactly `V - 1` edges
* Has no cycles

A **Minimum Spanning Tree** is the spanning tree whose total edge weight is minimum.

---

# Graph Used in the Program

The graph is represented using an adjacency matrix:

```java id="ebob8v"
int graph[][] = {
    {0,2,0,6,0},
    {2,0,3,8,5},
    {0,3,0,0,7},
    {6,8,0,0,9},
    {0,5,7,9,0}
};
```

The graph can be visualized as:

```text id="e8g32r"
      2
 0 -------- 1
 | \        | \
6|  \       |5 \3
 |   \      |   \
 3    \     |    2
  \    \    |   /
   \    \   |  /
    \    \  | /
      ---- 4
        7
```

---

# Working of Prim’s Algorithm

Prim’s Algorithm works as follows:

1. Start from any vertex (here vertex `0`)
2. Select the minimum weight edge connected to the visited vertices
3. Add the selected edge to MST
4. Repeat until all vertices are included

---

# Variables Used in the Program

## 1. `parent[]`

```java id="mvlp2y"
int parent[] = new int[V];
```

Stores the parent of each vertex in MST.

Example:

```text id="z6r0kq"
parent[1] = 0
```

means vertex `1` is connected to `0`.

---

## 2. `key[]`

```java id="xpl8v5"
int key[] = new int[V];
```

Stores the minimum edge weight needed to connect each vertex to MST.

Initially:

key=[\infty,\infty,\infty,\infty,\infty]

Then:

```java id="0m7q2d"
key[0] = 0;
```

because traversal starts from vertex `0`.

---

## 3. `mstSet[]`

```java id="z8gchm"
boolean mstSet[] = new boolean[V];
```

Tracks whether a vertex is included in MST or not.

Initially:

```text id="n8o5on"
[F F F F F]
```

---

# Function: `minkey()`

```java id="tkkjvd"
int minkey(int key[], boolean mstSet[])
```

This function finds the vertex with the minimum key value that is not yet included in MST.

It scans all vertices and returns the vertex with the smallest key value.

---

# Function: `printprims()`

```java id="z4wcfw"
void printprims(int parent[], int graph[][])
```

This function prints:

* MST edges
* Corresponding weights

---

# Function: `primMST()`

This is the main function implementing Prim’s Algorithm.

---

# Step-by-Step Explanation

## Step 1: Initialize Arrays

```java id="d6h72g"
Arrays.fill(key,Integer.MAX_VALUE);
```

All keys become infinity.

```java id="wymqls"
key[0] = 0;
```

Start from vertex `0`.

```java id="g3j9t8"
parent[0] = -1;
```

Root node has no parent.

---

# Dry Run of the Program

---

# Initial State

## Key Array

key=[0,\infty,\infty,\infty,\infty]

## MST Set

```text id="b6hpkd"
[F F F F F]
```

## Parent Array

```text id="7lwb7w"
[-1, -, -, -, -]
```

---

# Iteration 1

Choose minimum key vertex:

```text id="s0j3lu"
u = 0
```

Include vertex `0` in MST.

```text id="k6zqse"
mstSet = [T F F F F]
```

Check neighbors of `0`:

* Edge `0-1 = 2`
* Edge `0-3 = 6`

Update:

key=[0,2,\infty,6,\infty]

Parent:

```text id="fl4e6s"
[-1,0,-,0,-]
```

---

# Iteration 2

Choose minimum key:

```text id="l37frc"
u = 1
```

Include vertex `1`.

```text id="vzc3k6"
mstSet = [T T F F F]
```

Check neighbors:

* Edge `1-2 = 3`
* Edge `1-4 = 5`

Update:

key=[0,2,3,6,5]

Parent:

```text id="52kzvr"
[-1,0,1,0,1]
```

---

# Iteration 3

Choose minimum key:

```text id="o3r6aq"
u = 2
```

Include vertex `2`.

```text id="8nbhhq"
mstSet = [T T T F F]
```

Neighbor:

* Edge `2-4 = 7`

But current key of `4` is already `5`, so no update.

---

# Iteration 4

Choose minimum key:

```text id="b1j8pq"
u = 4
```

Include vertex `4`.

```text id="k4od4y"
mstSet = [T T T F T]
```

No better updates found.

---

# Iteration 5

Choose minimum key:

```text id="2v5s6o"
u = 3
```

Include vertex `3`.

```text id="jlwmvk"
mstSet = [T T T T T]
```

Traversal completed.

---

# Final Minimum Spanning Tree

Edges selected:

```text id="0vlqoq"
0 - 1   Weight = 2
1 - 2   Weight = 3
0 - 3   Weight = 6
1 - 4   Weight = 5
```

---

# Final Output

```text id="abg0n8"
Edge    Weight
0-1     2
1-2     3
0-3     6
1-4     5
```

---

# Total Minimum Cost

Total weight of MST:

2+3+6+5=16

So, the minimum cost of the spanning tree is:

MST\ Cost=16

---

# Time Complexity

The graph is represented using an adjacency matrix.

For every vertex, the algorithm scans all vertices to find the minimum key and update neighbors.

Therefore:

Time\ Complexity=O(V^2)

Where:

* `V` = Number of vertices

---

# Space Complexity

The program uses:

* `parent[]`
* `key[]`
* `mstSet[]`

Each array stores `V` elements.

Therefore:

Space\ Complexity=O(V)

---

# Advantages of Prim’s Algorithm

1. Finds minimum cost spanning tree
2. Works efficiently for dense graphs
3. Simple greedy approach
4. Useful in network design, cable layout, and road construction

---

# Applications of Prim’s Algorithm

* Network design
* Telephone networks
* Electrical wiring
* Road and railway systems
* Computer network routing

---

# Conclusion

The given Java program successfully implements Prim’s Algorithm using an adjacency matrix. The algorithm starts from vertex `0` and repeatedly selects the minimum weighted edge to construct the Minimum Spanning Tree. The final MST contains 4 edges with a minimum total cost of:

16
