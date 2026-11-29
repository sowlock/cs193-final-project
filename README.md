## Java Tetris

A single-player Tetris-style Java puzzle game with a Swing GUI and a console interface sharing the same game engine.

## The Problem

I wanted to build a small offline game while learning how Java handles changing game state, player input, and graphical interfaces. My goal was to implement the game rules first, then reuse those rules in a GUI without rewriting the engine.
Eisenhower Matrix and MVP

## How It Works

The player moves and rotates falling pieces to complete horizontal rows. Completed rows disappear, blocks above them move down, and the score increases. The game ends when a new piece cannot spawn.

This version (2.0) includes:

- A 10-column × 20-row board.
- Five shapes: I, S, O, L, and Z.
- Automatic falling every 0.5 seconds.
- Movement, clockwise rotation, and soft drop.
- Collision detection, row clearing, and scoring.
- Pause, resume, restart, and game-over detection.
- A desktop GUI and an optional console interface.

The program separates game rules from input and display:

- Board stores landed blocks and clears completed rows. (1.0)
- Tetromino defines the five shapes and their rotations. (1.0)
- Piece stores a falling shape’s position and rotation. (1.0)
- GameEngine handles movement, locking, spawning, scoring, and state changes. (1.0)
- GameState identifies running, paused, and game-over states. (1.0)
- GamePanel draws the board and pieces. (2.0)
- GameFrame connects the GUI controls and timer to the engine. (2.0)
- Main launches the GUI. (2.0)
- ConsoleMain provides a separate terminal interface using the same engine. (1.0)

The two interfaces create separate game sessions. They reuse the same engine code, rather than sharing one running game.

## System Diagram 
  /docs/Diagram.drawio.png

## Tech stack

- Language: Java.
- GUI: Swing.
- Graphics: AWT/Java2D.
- Timing: Swing Timer for the GUI; java.util.Timer for the console.
- Utilities: Random for piece selection and Scanner for console input.
- Tools: Git, GitHub, javac, and java.
- Storage: In-memory arrays and objects; no database or saved sessions.
- External dependencies and APIs: None.

## Setup and Run

### 1. Install the prerequisites

Install Git and a Java Development Kit version 17 or newer.
The JDK must include both java and javac.
Both Java commands should report version 17 or newer.

The GUI requires a graphical desktop session. Use the console version if you are running in a terminal only environment.

### 2. Clone the repository

git clone https://github.com/sowlock/cs193-final-project.git
For GUI, run src/Main.java, for terminal only, run src/tetris/console/ConsoleMain.java

### 3. Run the GUI (2.0)

After clone, use VS-code or other IDE to open repo, and run src/Main.java

A window opens with the game board on the left and the score,
instructions, pause button, and restart button on the right.

### GUI Controls

- Left arrow: move left.
- Right arrow: move right.
- Up arrow: rotate clockwise.
- Down arrow: move down one row.
- P: pause or resume.
- R: restart.
- Close the window: exit.

### Example Session

1. Launch the GUI. The score starts at 0.
2. Wait 0.5 seconds or 0.3 seconds for hard level. The active piece moves down one row.
3. Press Left. The piece moves left if the space is available.
4. Press Up. The piece rotates if the new position fits.
5. Complete one row. It disappears and the score increases by 100.
6. Press P. The board displays “Paused” and falling stops.
7. Press P again to resume, or R to clear the board and reset the score.

### Optional Console Version (1.0)

run src/tetris/console/ConsoleMain.java

Type a command and press Enter:

- a: move left.
- d: move right.
- w: rotate.
- s or an empty line: move down one row.
- p: pause or resume.
- r: restart.
- q: quit.

Pieces fall automatically every 0.5 seconds.

The score depends on the current session. The board uses @ for the
falling piece, shape letters for landed blocks, and dots for empty cells.

The console prints a new board after updates, so its output scrolls.
The GUI provides the smoother and better playing experience.

## Game Rules and Limitations

- Clearing 1, 2, 3, or 4 rows in one placement earns 100, 300, 500, or 800 points.
- Movement and soft drops do not award points.
- A blocked downward step locks the piece immediately.
- Invalid moves or rotations leave the piece unchanged.
- Pieces are chosen independently at random.
- Rotations use predefined shapes without wall kicks.
- Closing the application discards the current game and score.

## Roadmap

- [x] Define the project scope and five shapes. (1.0)
- [x] Implement board storage and piece rotations. (1.0)
- [x] Add movement and collision detection. (1.0)
- [x] Implement locking, row clearing, scoring, and spawning. (1.0)
- [x] Add pause, restart, and game-over states. (1.0)
- [x] Build the console interface. (1.0)
- [x] Add automatic falling every 0.5 seconds. (1.0)
- [x] Build the Swing board, window, and keyboard controls. (2.0) 
- [x] Reuse the original engine in the GUI. (2.0)
- [ ] Add a next-piece preview.
- [ ] Save local high scores.
- [x] Add levels with increasing speed. (2.1) (Schedule feature)
- [ ] Add a ghost piece, hard drop, and hold feature.

## Demo

https://youtu.be/0wJYRC1pLgc

## Old MVP / Old README version
- Important & Urgent — Do (Version 1.0 MVP):
  - A 10-column × 20-row board and five tetromino types: I, S, O, L, and Z. "checked"
  - Left/right movement, clockwise rotation, and collision checks. "checked"
  - Automatic downward movement and manual soft drop. "checked"
  - Piece locking, complete-row clearing, and score tracking. "checked"
  - Piece spawning, game-over detection, and restart. "checked"
  - A desktop GUI displaying the board, score, and game state, with keyboard controls. "checked"
  - Pause/resume so the player can stop and continue a session. "checked"

2.0: Finished building Tetris. Game is now runnable on a window.

- Important & Not Urgent — Schedule (Version 2.0+):
  - A next-piece preview.
  - Saved local high scores.
  - Levels with increasing fall speed.
  - A ghost piece and hard drop.
  - A hold-piece feature.
  - Wall kicks for rotations near obstacles.

- Not Important & Urgent — Delegate (Use existing Java libraries):
  - Window creation, buttons, and layout using Swing.
  - Drawing colored blocks and text using AWT/Java2D.
  - Keyboard-event dispatch using Swing key bindings.
  - Scheduling GUI ticks using `javax.swing.Timer.

- Not Important & Not Urgent — Delete (Cut from this project):
  - Online multiplayer and matchmaking.
  - User accounts and cloud synchronization.
  - A 3D game engine and elaborate animations.
  - An AI player or automated solver.
  - Custom music, sound effects, and theme packs.

Exact version 1.0 behavior

- Board: 10 columns and 20 visible rows. Locked blocks are stored separately from the falling piece.
- Pieces: I, S, O, L, and Z, represented using predefined rotation states. O rotation has no visible effect.
- Selection: Choose each new piece randomly from the five types: I, S, O, L, and Z.
- Spawning: Place a new piece at a defined top-center location. If its occupied cells cannot fit, enter game over.
- Movement: Left/right moves one cell when valid. Down attempts a one-cell soft drop. Up attempts a clockwise rotation. Invalid moves and rotations leave the piece unchanged; there are no wall kicks.
- Gravity: Attempt a downward step every 700 milliseconds while running. Keep this value configurable in the code; difficulty does not increase in version 1.0.
- Locking: When a gravity or soft-drop step cannot move the piece downward, lock it immediately. There is no lock delay.
- Rows: After locking, clear all full rows at once, shift surviving rows down, and insert empty rows at the top.
- Scoring: Award 100, 300, 500, or 800 points for clearing 1, 2, 3, or 4 rows in one placement. Movement alone awards no points.
- State: Start a new game when the application opens. Support running, paused, and game-over states. Pausing stops gameplay updates; restart resets board, score, state, and active piece.
- GUI: Show the board, score, controls, and a clear paused/game-over message. Provide a restart button and keyboard shortcuts: arrows for movement/rotation, P for pause/resume, and R for restart.
- Scope: One player, offline, one session at a time. No accounts, external assets, APIs, or persistent storage are required.

Game 2.0 Behavior:
- GUI: using Swing to build GUI for current game based on the game engine that was already completed.
- visual: Using different color for different block. A rectangal interface with Scoring & instruction % paused button & restart button on the right side, and tetris gaming on the left.

Project structure and responsibilities

Tetris/
├── README.md                 # Design outline, matrix, and milestone plan
├── .gitignore
├── src/
│   └── tetris/
│       ├── Main.java         # Final GUI entry point
│       ├── model/
│       │   ├── Board.java    # Locked cells, placement checks, row clearing
│       │   ├── Tetromino.java# Five types and their rotation states
│       │   └── Piece.java    # Active type, rotation, and board position
│       ├── engine/
│       │   ├── GameEngine.java # Movement, ticks, locking, spawning, score
│       │   └── GameState.java  # RUNNING, PAUSED, GAME_OVER
│       ├── console/
│       │   └── ConsoleMain.java # Temporary, turn-based debugging driver
│       └── ui/
│           ├── GameFrame.java # Window, labels, controls, and timer
│           └── GamePanel.java # Board rendering and key bindings
├── tests/
│   └── tetris/              # Rule and state-transition checks
└── docs/
    └── Tetris.png   # Diagram export


