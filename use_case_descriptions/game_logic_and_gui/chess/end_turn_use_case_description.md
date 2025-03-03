**Use case**: End Turn

**Iteration**: #1, last modification: March 2nd by Eric Moore

**Primary Actor**: Player

**Goal in context**: Finalize the current turn and switch control to the opponent.

**Preconditions**:
1. All validations (check, checkmate, stalemate) are complete.
2. No unresolved errors exist.

**Trigger**: Player confirms their move.

**Scenario**:
1. System increments turn counter.
2. System swaps active player (e.g., white → black).

**Post conditions**:
- Opponent becomes the active player(for our coding logic for now).

**Exceptions**:
1. If the player hasn't moved (ex came from failed gamble due to risking own king, return to move a piece)

**Priority**: **Essential**. Required for turn flow.

**When available**: By end of demo 2

**Frequency of use**: Every turn.

**Channel to actor**: GUI (turn indicator/clock update maybe?).

**Secondary actors**: None.

**Channel to secondary actors**: N/A

**Open issues**:
1. Implementing turn timers for timed games?