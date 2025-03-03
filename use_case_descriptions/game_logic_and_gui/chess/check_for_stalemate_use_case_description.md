**Use case**: Check for Stalemate

**Iteration**: #1, last modification: March 2nd by Eric Moore

**Primary Actor**: Player

**Goal in context**: Confirm the current player has no legal moves and is not in check.

**Preconditions**:
1. The game is in progress.
2. The player has no valid moves.
3. The player’s king is not in check.

**Trigger**: Player attempts to move but has no legal options.

**Scenario**:
1. System iterates through all current player’s pieces.
2. System confirms no legal moves exist.

**Post conditions**:
- Game ends in a stalemate (draw).

**Exceptions**:
1. **Undetected Moves**: Hidden legal moves exist.

**Priority**: **High**. Critical for endgame rules.

**When available**: By end of demo 3

**Frequency of use**: Rare (endgame scenarios).

**Channel to actor**: GUI (draw notification).

**Secondary actors**: None.

**Channel to secondary actors**: N/A

**Open issues**:
1. Handling stalemate with pinned pieces. 