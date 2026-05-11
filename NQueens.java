class NQueens {
private int N; // Board size (N x N)
private int[] queens; // Stores column positions of queens
private boolean[] column, diag1, diag2; //Attack constraints
public NQueens(int n) {
N = n;
queens = new int[N];
column = new boolean[N];
diag1 = new boolean[2 * N - 1];
diag2 = new boolean[2 * N - 1]; }
// Function to solve N-Queens
public void solve() {
placeQueen(0); }
// Backtracking function to place queens
private void placeQueen(int row) {
if (row == N) {
printSolution();
return;
}
for (int col = 0; col < N; col++) {
if (!column[col] && !diag1[row - col +
N - 1] && !diag2[row + col]) {
// Place Queen
queens[row] = col;
column[col] = diag1[row - col + N
- 1] = diag2[row + col] = true;
placeQueen(row + 1); // Recurse for next row
// Backtrack: Remove Queen
column[col] = diag1[row - col + N
- 1] = diag2[row + col] = false; }}}
// Function to print board
private void printSolution() {
for (int i = 0; i < N; i++) {
for (int j = 0; j < N; j++) {
System.out.print((queens[i] == j ?
"Q " : ". ")); }
System.out.println(); }
System.out.println(); }
// Main method to run the program
public static void main(String[] args) {
int n = 4; // Change N for different board sizes
NQueens q = new NQueens(n);
q.solve();
}}
/*# N-Queens Problem Using Backtracking

The given Java program solves the **N-Queens Problem** using the **Backtracking Algorithm**. The N-Queens problem is a classic problem in Artificial Intelligence and Data Structures where `N` queens must be placed on an `N × N` chessboard such that no two queens attack each other.

A queen in chess can attack:

* Horizontally
* Vertically
* Diagonally

The objective is to place all queens safely on the board.

---

# Example of 4-Queens Problem

For `N = 4`, we must place 4 queens on a `4 × 4` board.

One valid solution is:

```text id="w6pnwy"
. Q . .
. . . Q
Q . . .
. . Q .
```

Another valid solution is:

```text id="fh3tzg"
. . Q .
Q . . .
. . . Q
. Q . .
```

---

# Concept of Backtracking

Backtracking is a recursive problem-solving technique.

The algorithm:

1. Places a queen in a safe position
2. Recursively places queens in the next rows
3. If no safe position exists, it removes the previously placed queen
4. Tries another position

This process is called **Backtracking**.

---

# Data Structures Used

---

# 1. `queens[]`

```java id="h7lq4g"
private int[] queens;
```

Stores the column position of queens.

Example:

```text id="r6r4sm"
queens[2] = 1
```

means:

* Queen in row `2`
* Placed at column `1`

---

# 2. `column[]`

```java id="oqmznf"
private boolean[] column;
```

Checks whether a column already contains a queen.

If:

```java id="1e6mpx"
column[2] = true
```

then column `2` is occupied.

---

# 3. `diag1[]`

```java id="wq34pi"
private boolean[] diag1;
```

Tracks left diagonals (`row - col`).

Formula:

row-col+N-1

---

# 4. `diag2[]`

```java id="rt3vvl"
private boolean[] diag2;
```

Tracks right diagonals (`row + col`).

Formula:

row+col

---

# Constructor Explanation

```java id="1gzr4v"
public NQueens(int n)
```

This constructor:

* Initializes board size
* Creates arrays
* Prepares attack-checking arrays

For `N = 4`:

```text id="cx44vs"
queens = [0 0 0 0]
column = [F F F F]
diag1  = [F F F F F F F]
diag2  = [F F F F F F F]
```

---

# Function: `solve()`

```java id="6v48s7"
public void solve()
```

Starts the solving process by calling:

```java id="5t4oqh"
placeQueen(0);
```

which means:

* Start placing queens from row `0`

---

# Function: `placeQueen(int row)`

This is the main recursive backtracking function.

---

# Step 1: Check Base Condition

```java id="e0yzru"
if (row == N)
```

If all queens are placed:

* Print the solution
* Return

---

# Step 2: Try All Columns

```java id="2u0z76"
for (int col = 0; col < N; col++)
```

The algorithm tries every column in the current row.

---

# Step 3: Check Safe Position

```java id="7fc07r"
if (!column[col] &&
    !diag1[row - col + N - 1] &&
    !diag2[row + col])
```

The queen can be placed only if:

* Column is free
* Left diagonal is free
* Right diagonal is free

---

# Step 4: Place Queen

```java id="bgrdd1"
queens[row] = col;
```

Store queen position.

Mark attacks:

```java id="6g1f3d"
column[col] = true;
diag1[row - col + N - 1] = true;
diag2[row + col] = true;
```

---

# Step 5: Recursive Call

```java id="6mjy0g"
placeQueen(row + 1);
```

Move to next row.

---

# Step 6: Backtracking

If no solution is found:

```java id="0ggsmu"
column[col] = false;
diag1[row - col + N - 1] = false;
diag2[row + col] = false;
```

Remove queen and try another position.

---

# Dry Run for N = 4

---

# Initial Empty Board

```text id="f89j0o"
. . . .
. . . .
. . . .
. . . .
```

---

# Step 1: Place Queen in Row 0

Try column `0`.

Place queen at `(0,0)`.

```text id="a6v6b5"
Q . . .
. . . .
. . . .
. . . .
```

---

# Step 2: Row 1

Columns checked:

* Column 0 → attacked
* Column 1 → diagonal attack
* Column 2 → safe

Place queen at `(1,2)`.

```text id="c84o9o"
Q . . .
. . Q .
. . . .
. . . .
```

---

# Step 3: Row 2

No safe position available.

So backtrack:

* Remove queen from `(1,2)`

Try next column.

Place queen at `(1,3)`.

```text id="66ft9u"
Q . . .
. . . Q
. . . .
. . . .
```

---

# Step 4: Row 2

Safe position:

* Column `1`

Place queen at `(2,1)`.

```text id="v0k2w1"
Q . . .
. . . Q
. Q . .
. . . .
```

---

# Step 5: Row 3

No safe position available.

Backtrack again.

The algorithm continues trying different positions.

---

# Final Solution 1

```text id="cicr1z"
. Q . .
. . . Q
Q . . .
. . Q .
```

---

# Final Solution 2

```text id="2khb8x"
. . Q .
Q . . .
. . . Q
. Q . .
```

---

# Output of Program

```text id="m9q3em"
. Q . .
. . . Q
Q . . .
. . Q .

. . Q .
Q . . .
. . . Q
. Q . .
```

---

# Time Complexity

In the worst case, the algorithm tries many possible arrangements.

The approximate complexity is:

Time\ Complexity=O(N!)

because:

* First row has `N` choices
* Second row has `N-1`
* Third row has `N-2`
* and so on

---

# Space Complexity

The program uses:

* Recursion stack
* Arrays for columns and diagonals

Therefore:

Space\ Complexity=O(N)

---

# Advantages of Backtracking

1. Efficient pruning of invalid solutions
2. Avoids unnecessary computations
3. Finds all possible solutions
4. Easy recursive implementation

---

# Applications of N-Queens

* Artificial Intelligence
* Constraint Satisfaction Problems
* Puzzle solving
* Game development
* Scheduling problems

---

# Conclusion

The given Java program successfully solves the N-Queens problem using the Backtracking technique. The algorithm places queens row by row and checks whether each position is safe. If a conflict occurs, it backtracks and tries another position. For `N = 4`, the program finds two valid solutions.
