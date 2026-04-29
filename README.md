#  Sudoku Game with Backtracking Solver (Java Swing)

##  Description

This project is a desktop Sudoku game implemented in Java using Swing. It features an interactive graphical user interface, multiple difficulty levels, and a built-in backtracking algorithm capable of solving Sudoku puzzles automatically.

The application demonstrates object-oriented programming principles, event-driven GUI design, and algorithmic problem-solving techniques. While the architecture is not strictly MVC, it follows a partially separated design between UI and core game logic.

---

##  Features

*  Interactive 9×9 Sudoku board
*  Backtracking-based Sudoku solver
*  "Speed Solve" feature (auto-completes the puzzle)
*  Difficulty levels:

  * Easy
  * Medium
  * Hard
*  Game timer
*  “One Wrong” challenge mode
*  Restart and new game options
*  Simple player login system

---

##  Project Structure

```
src/
│
├── App.java              # Application entry point
├── LoginWindow.java     # Login UI
├── GameWindow.java      # Main game interface (UI + control logic)
├── Sudoku.java          # Core game logic and solver
├── Profile.java         # Player data model
```

---

##  Algorithm

The Sudoku solver is implemented using a **recursive backtracking algorithm**:

1. Find an empty cell in the grid
2. Try placing numbers from 1 to 9
3. Check constraints:

   * Row validity
   * Column validity
   * 3×3 subgrid validity
4. Recursively attempt to solve the rest of the board
5. Backtrack if a conflict occurs

This approach guarantees a valid solution if one exists.

---

##  How to Run

Make sure you have Java installed, then run:

```bash
javac *.java
java App
```

---

##  Technologies Used

* Java
* Java Swing (GUI)
* Object-Oriented Programming (OOP)
* Backtracking Algorithm

---

##  Notes & Limitations

* The puzzle generation method is **basic** and does not guarantee a unique solution.
* The architecture mixes UI and control logic in some parts (can be improved with full MVC separation).
* String comparisons in event handling should use `.equals()` instead of `==` (recommended improvement).
* Some parts of the code use fixed values (e.g., grid size = 9), which could be refactored into constants.

---

##  Future Improvements

* Improve puzzle generation to ensure **unique and valid Sudoku boards**
* Refactor code into a full **MVC architecture**
* Add persistent **score tracking system**
* Store player history (e.g., file or database)
* Add hint system for better user experience
* Improve UI/UX design

---

##  Demo

*(Add screenshots here for better presentation — highly recommended for GitHub)*

---

##  Summary

This project highlights the combination of **GUI development** and **algorithmic problem solving**, making it a strong example of applying computer science fundamentals in a practical application.
