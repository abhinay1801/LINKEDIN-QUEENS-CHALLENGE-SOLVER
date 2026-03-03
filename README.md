# LinkedIn Queens Challenge Solver

A Java implementation of the LinkedIn Queens Challenge using recursive backtracking.
This program places exactly N queens on an N × N grid partitioned into N colored regions, satisfying row, column, color, and adjacency constraints.

---

## Problem Description

Place N Queens on an N × N board such that:

- Exactly one Queen per row.
- Exactly one Queen per column.
- Exactly one Queen per color region (1 to N) .
- No two Queens are adjacent (including diagonally) .

### Unlike the Classical N-Queens Problem:

- Long diagonal attacks are allowed.
- Only immediate 8-direction adjacency is restricted.
- The board is divided into custom color regions.

---

## Features

- Supports any positive integer N.
- Validates input color IDs (must be between 1 and N).
- Uses recursive backtracking (DFS).
- Efficient pruning using column, color, and adjacency checks
- Clear console output:
  - `Q` for Queen
  - `.` for empty cell

---

## How It Works

1. Enter grid size `N`
2. Provide an `N × N` color grid
3. Program validates the input
4. Queens are placed row by row
5. For each cell, it checks:
   - Column unused
   - Color unused
   - No adjacent Queen
6. If valid, place Queen and move to next row
7. If stuck, backtrack
8. Print solution or:

```
No solution exists.
```

---

## Algorithm

Uses Depth-First Search (DFS) with Backtracking

```text
solve(row):
    if row == N:
        solution found

    for each column:
        if column free AND color free AND no adjacent queen:
            place queen
            solve(row + 1)
            backtrack if needed
```

---

## Complexity

### Time Complexity (Worst Case)

```
O(N!)
```

### Space Complexity

- `O(N²)` for grid and result matrix  
- `O(N)` for tracking arrays and recursion stack  

Pruning significantly reduces practical runtime.

---

## Example (N = 4)

### Input Grid

```
1 1 1 2
1 1 2 2
3 3 3 4
4 4 4 4
```

### Output

```
. Q . .
. . . Q
Q . . .
. . Q .
```

---

## Author

Abhinay Reddy