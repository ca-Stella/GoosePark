**Use case**: Check Capture

**Iteration**: #1, last modification: March 2nd by Eric Moore

**Primary Actor**: Player

**Goal in context**: Remove the opponent's piece from the board when a valid move results in a capture.

**Preconditions**:

1. The game is in progress.

2. It is the player’s turn.

3. The selected piece belongs to the player.

4. The destination square contains an opponent’s piece.

5. The move has been verified as valid by **Verify Valid Move(Check use case)**.

**Trigger**: The destination square contains an opponent’s piece after a valid move is confirmed.

**Scenario**:

1. System removes the opponent’s piece from the board.

**Post conditions**:

- The opponent’s piece is removed from the board.

- The player’s piece is placed in the destination square.

- The player is given a token to gamble a pawn in the case a piece was captured

**Exceptions**:

1. No opponent’s piece present - nothing happens instead.

**Priority**: **Essential**. Necessary for capturing pieces during gameplay.

**When available**: By end of demo 2

**Frequency of use**: Whenever a player’s move results in a capture.

**Channel to actor**: Graphical user interface (visual removal of the captured piece).

**Secondary actors**: None.

**Channel to secondary actors**: N/A

**Open issues**:

1. Handling special captures such as en passant.

2. Updating the game state for captured pieces (e.g., counting material).