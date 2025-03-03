**Use case**: Move a Piece

**Iteration**: #1, last modification: March 2nd by Eric Moore  

**Primary Actor**: Player

**Goal in context**: Successfully move a chess piece to a new position on the board according to game rules.

**Preconditions**:
1. The game is in progress.
2. It is the player’s turn.
3. The selected piece belongs to the player.


**Trigger**: The player selects a piece and chooses a destination square.

**Scenario**:
1. Player selects a piece to move.
2. System executes **Verify Valid Move(check use case)** to confirm the move adheres to chess rules.
3. If the destination square contains an opponent’s piece, system extends to **Check Capture(check use case)**.
4. System updates the board to reflect the new position.


**Post conditions**:
- The piece is moved to the new position.
- If applicable, the opponent’s piece is removed from the board.


**Exceptions**:
1. Invalid Move - The move violates chess rules; system cancels the action and notifies the player.
2. King in Check - The move leaves the player’s king in check; system reverts the move.


**Priority**: **Essential**. Core functionality for gameplay.

**When available**: By end of demo 2

**Frequency of use**: Every turn

**Channel to actor**: Graphical user interface (drag-and-drop or click-to-move).

**Secondary actors**: None.

**Channel to secondary actors**: N/A

**Open issues**:
1. Handling edge cases like en passant or castling.
2. Synchronization delays in online multiplayer mode.  