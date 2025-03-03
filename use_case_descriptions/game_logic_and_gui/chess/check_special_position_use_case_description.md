**Use case**: Check Special Position

**Iteration**: #1, last modification: March 2nd by Eric Moore

**Primary Actor**: Player

**Goal in context**: Verify if the game state matches a special condition (e.g., check, stalemate, checkmate).

**Preconditions**:
1. The game is in progress.
2. A valid move has been executed.

**Trigger**: Completion of a player’s move.

**Scenario**:
1. System identifies potential special conditions (check, stalemate, checkmate).
2. System delegates to specialized checks:
    - **Check for Check(check use case)** 
    - **Check for Stalemate(check use case)** 
    - **Check for Checkmate(check use case)** 

**Post conditions**:
- Special game state (check, stalemate, checkmate) is confirmed or ruled out.

**Exceptions**:
N/A

**Priority**: **Essential**. Core to game state management.

**When available**: By end of demo 2

**Frequency of use**: After every move.

**Channel to actor**: GUI (status alerts).

**Secondary actors**: None.

**Channel to secondary actors**: N/A

**Open issues**:
1. Edge cases with simultaneous checks (e.g., double-check).  