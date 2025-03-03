**Use case**: Check for Checkmate

**Iteration**: #1, last modification: March 2nd by Eric Moore

**Primary Actor**: Player

**Goal in context**: Confirm the opponent’s king is in check with no legal escape.

**Preconditions**:
1. The opponent’s king is in check.
2. All potential escape moves are blocked or invalid.

**Trigger**: Check persists after evaluating all opponent responses.

**Scenario**:
1. System confirms the king is in check.
2. System verifies no legal moves resolve the check.

**Post conditions**:
- Game ends in victory for the current player.

**Exceptions**:
1. **False Checkmate**: Undetected escape exists.

**Priority**: **Essential**. Core win condition.

**When available**: By end of demo 2

**Frequency of use**: When check is detected.

**Channel to actor**: GUI (victory screen).

**Secondary actors**: None.

**Channel to secondary actors**: N/A

**Open issues**:
N/A