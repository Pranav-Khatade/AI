import java.util.*;
class Node {
    int[][] state;
    int x, y;          // blank tile position
    int g, h, f;       // costs
    Node parent;
    Node(int[][] state, int x, int y, int g, Node parent) {
        this.state = state;
        this.x = x;
        this.y = y;
        this.g = g;
        this.parent = parent;
        this.h = calculateHeuristic(state);
        this.f = this.g + this.h;
    }
    // Misplaced tiles heuristic
    static int calculateHeuristic(int[][] state) {
        int[][] goal = {
            {1,2,3},
            {4,5,6},
            {7,8,0}
        };
        int count = 0;
        for(int i=0;i<3;i++) {
            for(int j=0;j<3;j++) {
                if(state[i][j] != 0 && state[i][j] != goal[i][j])
                    count++;
            }
        }
        return count;
    }
}
public class AStar8Puzzle {

    static void printState(int[][] state) {
        for(int i=0;i<3;i++) {
            for(int j=0;j<3;j++)
                System.out.print(state[i][j] + " ");
            System.out.println();
        }
        System.out.println();
    }
    static boolean isGoal(int[][] state) {
        int[][] goal = {
            {1,2,3},
            {4,5,6},
            {7,8,0}
        };
        return Arrays.deepEquals(state, goal);
    }
    static int[][] copy(int[][] state) {
        int[][] newState = new int[3][3];
        for(int i=0;i<3;i++)
            newState[i] = state[i].clone();
        return newState;
    }
    static void solve(int[][] start, int x, int y) {
        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingInt(n -> n.f));
        Set<String> closed = new HashSet<>();
        open.add(new Node(start, x, y, 0, null));

        int[] dx = {1,-1,0,0};
        int[] dy = {0,0,1,-1};
        while(!open.isEmpty()) {
            Node current = open.poll();
            if(isGoal(current.state)) {
                System.out.println(" Goal Reached!\nSolution Path:");
                printPath(current);
                return;
            }
            closed.add(Arrays.deepToString(current.state));
            for(int i=0;i<4;i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];
                if(nx>=0 && nx<3 && ny>=0 && ny<3) {
                    int[][] newState = copy(current.state);
                    // swap
                    newState[current.x][current.y] = newState[nx][ny];
                    newState[nx][ny] = 0;
                    if(closed.contains(Arrays.deepToString(newState)))
                        continue;
                    open.add(new Node(newState, nx, ny, current.g + 1, current));
                }
            }
        }
        System.out.println(" No Solution Found");
    }
    static void printPath(Node node) {
        if(node == null) return;
        printPath(node.parent);
        printState(node.state);
    }
    public static void main(String[] args) {

        int[][] start = {
            {1,2,3},
            {4,0,6},
            {7,5,8}
        };
        solve(start, 1, 1);
    }
}
/*# A* Algorithm for 8-Puzzle Problem

The given Java program solves the **8-Puzzle Problem** using the **A* (A-Star) Search Algorithm**. The 8-puzzle consists of a `3 × 3` board containing numbers from `1` to `8` and one empty space represented by `0`. The objective is to move the tiles so that the initial state reaches the goal state.

The goal state in the program is:

```text id="hff02q"
1 2 3
4 5 6
7 8 0
```

where `0` represents the blank space.

---

# Concept of A* Algorithm

A* is an **informed search algorithm** used for pathfinding and problem-solving. It selects the best node based on the cost function:

f(n)=g(n)+h(n)

Where:

* `g(n)` = Actual cost from start node to current node
* `h(n)` = Heuristic value (estimated cost to reach goal)
* `f(n)` = Total estimated cost

The algorithm always expands the node with the smallest `f(n)` value.

---

# Heuristic Function Used

The program uses the **Misplaced Tiles Heuristic**.

It counts the number of tiles that are not in their correct position.

Example:

```text id="j4iw3h"
1 2 3
4 0 6
7 5 8
```

Misplaced tiles:

* `5`
* `8`

Therefore:

h(n)=2

---

# Structure of Node Class

The `Node` class stores information about each puzzle state.

```java id="ocjyrm"
int[][] state;
```

Stores the puzzle board.

---

```java id="5wlx6e"
int x, y;
```

Stores position of blank tile (`0`).

---

```java id="dudl4p"
int g, h, f;
```

Stores:

* `g` = path cost
* `h` = heuristic cost
* `f = g + h`

---

```java id="n0ev1p"
Node parent;
```

Stores parent node for printing solution path.

---

# Constructor Explanation

```java id="cjlwmg"
Node(int[][] state, int x, int y, int g, Node parent)
```

This constructor:

1. Stores puzzle state
2. Stores blank tile position
3. Stores path cost
4. Calculates heuristic
5. Calculates total cost

---

# Heuristic Calculation Function

```java id="77z9ci"
static int calculateHeuristic(int[][] state)
```

This function compares the current state with the goal state.

If a tile is misplaced:

```java id="4ujgr4"
count++;
```

Finally, it returns the number of misplaced tiles.

---

# Goal Checking Function

```java id="3r89lc"
static boolean isGoal(int[][] state)
```

This function checks whether the current state equals the goal state using:

```java id="t9ycwa"
Arrays.deepEquals(state, goal)
```

---

# Copy Function

```java id="v6lhln"
static int[][] copy(int[][] state)
```

Creates a duplicate of the puzzle state before making moves.

This avoids changing the original state.

---

# Priority Queue (Open List)

```java id="2s6uzt"
PriorityQueue<Node> open
```

The priority queue stores nodes in increasing order of `f(n)`.

The node with minimum `f(n)` is selected first.

---

# Closed Set

```java id="rj4h9w"
Set<String> closed = new HashSet<>();
```

Stores already visited states to avoid repeated processing.

---

# Movement Directions

```java id="kgdhl7"
int[] dx = {1,-1,0,0};
int[] dy = {0,0,1,-1};
```

Represents four possible moves of blank tile:

| Move     | Meaning |
| -------- | ------- |
| `(1,0)`  | Down    |
| `(-1,0)` | Up      |
| `(0,1)`  | Right   |
| `(0,-1)` | Left    |

---

# Initial Puzzle State

```text id="m9iz82"
1 2 3
4 0 6
7 5 8
```

Blank tile position:

```text id="74v50w"
x = 1
y = 1
```

---

# Dry Run of A* Algorithm

---

# Step 1: Initial State

```text id="k9o76h"
1 2 3
4 0 6
7 5 8
```

Misplaced tiles:

* 5
* 8

So:

g(n)=0

h(n)=2

f(n)=0+2=2

This node is inserted into the priority queue.

---

# Step 2: Expand Initial State

Possible moves of blank tile:

## Move Down

```text id="m2kgb4"
1 2 3
4 5 6
7 0 8
```

Misplaced tile:

* 8

g(n)=1

h(n)=1

f(n)=1+1=2

---

## Move Up

```text id="xft2kk"
1 0 3
4 2 6
7 5 8
```

Misplaced tiles:

* 2
* 5
* 8

f(n)=1+3=4

---

## Move Right

```text id="n8gnz8"
1 2 3
4 6 0
7 5 8
```

Misplaced tiles:

* 6
* 5
* 8

f(n)=1+3=4

---

## Move Left

```text id="2w4rmb"
1 2 3
0 4 6
7 5 8
```

Misplaced tiles:

* 4
* 5
* 8

f(n)=1+3=4

---

# Step 3: Choose Minimum f(n)

The algorithm selects:

```text id="td6lhw"
1 2 3
4 5 6
7 0 8
```

because it has smallest `f(n)`.

---

# Step 4: Expand Next State

Move blank tile right:

```text id="1ejh67"
1 2 3
4 5 6
7 8 0
```

This is the goal state.

---

# Goal State Reached

```text id="0xmhvj"
1 2 3
4 5 6
7 8 0
```

The algorithm stops.

---

# Solution Path Printed

```text id="jlwmk5"
1 2 3
4 0 6
7 5 8

1 2 3
4 5 6
7 0 8

1 2 3
4 5 6
7 8 0
```

---

# Time Complexity

The time complexity of A* depends on:

* Branching factor (`b`)
* Depth of solution (`d`)

Worst-case complexity:

Time\ Complexity=O(b^d)

For the 8-puzzle:

* `b ≈ 4` possible moves
* `d` = depth of solution

A* is usually much faster than brute-force search because of heuristics.

---

# Space Complexity

A* stores:

* Open list
* Closed list
* Generated states

Therefore:

Space\ Complexity=O(b^d)

---

# Advantages of A* Algorithm

1. Finds optimal solution
2. Faster than uninformed search
3. Uses heuristic guidance
4. Efficient for pathfinding problems

---

# Applications of A*

* Puzzle solving
* Robotics
* GPS navigation
* Game AI
* Route optimization

---

# Conclusion

The given Java program successfully solves the 8-puzzle problem using the A* search algorithm. The algorithm uses the evaluation function:

f(n)=g(n)+h(n)

and the misplaced tiles heuristic to efficiently reach the goal state. The solution is found by expanding the node with the minimum estimated cost until the goal configuration is achieved.
