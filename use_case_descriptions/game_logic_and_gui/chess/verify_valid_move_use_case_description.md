**Use case**: Verify Valid Move

**Iteration**: #1, last modification: March 2nd by Eric Moore

**Primary Actor**: Player

**Goal in context**: Confirm the selected move adheres to chess rules, including piece movement, path validity, and king safety.

**Preconditions**:
1. The game is in progress.
2. It is the player’s turn.
3. The selected piece belongs to the player.
4. The destination square is selected.

**Trigger**: The player selects a destination square for the chosen piece.

**Scenario**:
1. System checks if the destination is allowed for the piece type (e.g., bishop moves diagonally, pawns capture diagonally).
2. System verifies the path is unobstructed (for pieces like rook, bishop, queen).
3. System ensures the move does not leave the player’s king in check.

**Post conditions**:
- The move is validated as legal, enabling the system to proceed.

**Exceptions**:
1. **Invalid Move**: The move violates chess rules; system cancels the action and notifies the player.
2. **King in Check**: The move exposes the king to check; system rejects the move.

**Priority**: **Essential**. Critical for enforcing game rules.

**When available**: By end of demo 2

**Frequency of use**: Every move attempt.

**Channel to actor**: GUI (automatic validation after destination selection).

**Secondary actors**: None.

**Channel to secondary actors**: N/A

**Open issues**:
1. Handling special moves like castling or pawn promotion or en passant