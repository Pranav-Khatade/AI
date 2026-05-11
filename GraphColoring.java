class GraphColoring {
    private int V;  // Number of vertices
    private int[][] graph; // Adjacency matrix
    private int[] colors;  // Colors assigned to vertices
    private String[] colorNames = {"", "Red", "Green", "Blue"}; // Mapping for color codes

    public GraphColoring(int[][] adjacencyMatrix, int numColors) {
        V = adjacencyMatrix.length;
        graph = adjacencyMatrix;
        colors = new int[V]; // Default initialized to 0 (no color)
    }

    // Function to check if it's safe to color a vertex
    private boolean isSafe(int v, int c) {
        for (int i = 0; i < V; i++) {
            if (graph[v][i] == 1 && colors[i] == c) {
                return false;
            }
        }
        return true;
    }

    // Backtracking function to color the graph
    private boolean solveGraphColoring(int v, int m) {
        if (v == V) {
            printSolution();
            return true;
        }

        for (int c = 1; c <= m; c++) {
            if (isSafe(v, c)) {
                colors[v] = c;
                if (solveGraphColoring(v + 1, m)) {
                    return true;
                }
                colors[v] = 0; // Backtrack
            }
        }
        return false;
    }

    // Function to print the color assignment with names
    private void printSolution() {
        System.out.println("Vertex Colors:");
        for (int i = 0; i < V; i++) {
            System.out.println("Vertex " + i + " -> " + colorNames[colors[i]]);
        }
    }

    // Function to start the coloring process
    public void solve(int m) {
        if (!solveGraphColoring(0, m)) {
            System.out.println("No solution exists.");
        }
    }

    // Main function to run the program
    public static void main(String[] args) {
        int[][] graph = {
            {0, 1, 1, 1},
            {1, 0, 1, 0},
            {1, 1, 0, 1},
            {1, 0, 1, 0}
        };
        int numColors = 3;  // Red, Green, Blue
        GraphColoring gc = new GraphColoring(graph, numColors);
        gc.solve(numColors);
    }
}
/*# Graph Coloring Problem Using Backtracking

The given Java program solves the **Graph Coloring Problem** using the **Backtracking Algorithm**. The objective of graph coloring is to assign colors to all vertices of a graph such that no two adjacent vertices have the same color.

In this program:

* The graph is represented using an adjacency matrix.
* Three colors are used:

  * Red
  * Green
  * Blue

The algorithm tries to color each vertex one by one and uses backtracking whenever a conflict occurs.

---

# Concept of Graph Coloring

Graph coloring is a problem in which colors are assigned to graph vertices under the following condition:

```text id="4b0fw5"
No two adjacent vertices should have the same color.
```

Two vertices are adjacent if they are connected by an edge.

---

# Graph Used in the Program

The adjacency matrix is:

```java id="86e7to"
int[][] graph = {
    {0, 1, 1, 1},
    {1, 0, 1, 0},
    {1, 1, 0, 1},
    {1, 0, 1, 0}
};
```

This graph can be represented as:

```text id="m79o9g"
      1
     / \
    /   \
   0-----2
    \   /
      3
```

Connections:

* Vertex 0 → connected to 1, 2, 3
* Vertex 1 → connected to 0, 2
* Vertex 2 → connected to 0, 1, 3
* Vertex 3 → connected to 0, 2

---

# Colors Used

The program uses:

```java id="sy36w7"
private String[] colorNames = {"", "Red", "Green", "Blue"};
```

Color mapping:

| Number | Color |
| ------ | ----- |
| 1      | Red   |
| 2      | Green |
| 3      | Blue  |

---

# Data Members Used

---

# 1. `V`

```java id="2ikg6e"
private int V;
```

Stores the number of vertices.

For this graph:

V=4

---

# 2. `graph[][]`

```java id="z3zjlwm"
private int[][] graph;
```

Stores adjacency matrix of graph.

---

# 3. `colors[]`

```java id="zpb34j"
private int[] colors;
```

Stores assigned colors for each vertex.

Initially:

```text id="g8lcxj"
[0 0 0 0]
```

where `0` means no color assigned.

---

# Constructor Explanation

```java id="lcow10"
public GraphColoring(int[][] adjacencyMatrix, int numColors)
```

This constructor:

1. Stores graph
2. Stores number of vertices
3. Initializes color array

---

# Function: `isSafe()`

```java id="q55m20"
private boolean isSafe(int v, int c)
```

This function checks whether assigning color `c` to vertex `v` is safe.

It checks all adjacent vertices:

```java id="mkwf8y"
if (graph[v][i] == 1 && colors[i] == c)
```

If any adjacent vertex already has the same color:

* Return `false`

Otherwise:

* Return `true`

---

# Function: `solveGraphColoring()`

```java id="agjlwm"
private boolean solveGraphColoring(int v, int m)
```

This is the main recursive backtracking function.

Parameters:

* `v` → current vertex
* `m` → number of colors

---

# Step-by-Step Working

---

# Step 1: Base Condition

```java id="v7fvfw"
if (v == V)
```

If all vertices are colored:

* Print solution
* Return `true`

---

# Step 2: Try All Colors

```java id="trazse"
for (int c = 1; c <= m; c++)
```

Try every color from `1` to `m`.

---

# Step 3: Check Safety

```java id="gn3uyd"
if (isSafe(v, c))
```

If the color is safe:

* Assign the color

---

# Step 4: Assign Color

```java id="8f3m2w"
colors[v] = c;
```

---

# Step 5: Recursive Call

```java id="5pcnlm"
solveGraphColoring(v + 1, m)
```

Move to next vertex.

---

# Step 6: Backtracking

If coloring fails:

```java id="ngy91p"
colors[v] = 0;
```

Remove color and try another one.

---

# Dry Run of the Program

---

# Initial State

Vertices:

```text id="6evlpw"
0 1 2 3
```

Colors array:

```text id="uowjlwm"
[0 0 0 0]
```

---

# Step 1: Color Vertex 0

Try:

* Red → Safe

Assign:

```text id="1e6rtv"
Vertex 0 = Red
```

Colors:

```text id="eq4x6m"
[1 0 0 0]
```

---

# Step 2: Color Vertex 1

Try:

* Red → Not safe (connected to 0)

Try:

* Green → Safe

Assign:

```text id="g4nyz4"
Vertex 1 = Green
```

Colors:

```text id="tjlwmn"
[1 2 0 0]
```

---

# Step 3: Color Vertex 2

Try:

* Red → Not safe (connected to 0)
* Green → Not safe (connected to 1)
* Blue → Safe

Assign:

```text id="jsmfxs"
Vertex 2 = Blue
```

Colors:

```text id="13jv4d"
[1 2 3 0]
```

---

# Step 4: Color Vertex 3

Try:

* Red → Not safe (connected to 0)
* Green → Safe

Assign:

```text id="3pjr5d"
Vertex 3 = Green
```

Colors:

```text id="h7gj3q"
[1 2 3 2]
```

All vertices are colored successfully.

---

# Final Color Assignment

```text id="u5okjlwm"
Vertex 0 -> Red
Vertex 1 -> Green
Vertex 2 -> Blue
Vertex 3 -> Green
```

---

# Output of Program

```text id="u0u2yw"
Vertex Colors:
Vertex 0 -> Red
Vertex 1 -> Green
Vertex 2 -> Blue
Vertex 3 -> Green
```

---

# Time Complexity

In the worst case:

* Each vertex can take `m` colors
* Total possibilities:

m^V

Therefore:

Time\ Complexity=O(m^V)

Where:

* `m` = number of colors
* `V` = number of vertices

---

# Space Complexity

The program uses:

* Color array
* Recursion stack

Therefore:

Space\ Complexity=O(V)

---

# Advantages of Graph Coloring

1. Efficient conflict detection
2. Uses backtracking for optimization
3. Solves constraint satisfaction problems
4. Works for scheduling and allocation problems

---

# Applications of Graph Coloring

* Timetable scheduling
* Register allocation in compilers
* Map coloring
* Frequency assignment
* Sudoku solving

---

# Conclusion

The given Java program successfully solves the Graph Coloring Problem using the Backtracking technique. The algorithm assigns colors to vertices while ensuring that no adjacent vertices share the same color. If a conflict occurs, the algorithm backtracks and tries another color. For the given graph, the program successfully colors all vertices using three colors: Red, Green, and Blue.
