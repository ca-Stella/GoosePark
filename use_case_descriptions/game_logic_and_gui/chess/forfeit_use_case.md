**Use case**: Forfeit

**Iteration**: #1, last modification: March 2 by *Tysen Meroniuk*

**Primary Actor**:
Player

**Goal in context**:
The player voluntarily resigns from the game, awarding victory to the opponent.

**Preconditions**:
- The game is in progress.

**Trigger**:
- The player chooses to forfeit.

**Scenario**:
1. The player selects the "Forfeit" option.
2. The game confirms the action (e.g., "Are you sure you want to forfeit?").
3. If confirmed, the game declares the opponent the winner.
4. The game ends, and results are sent to the server (see end_game_use_case.md).

**Post conditions**:
- The game ends with the opponent declared the winner.
- The results are sent to the server (see end_game_use_case.md).

**Exceptions**:
1. **Accidental Forfeit** - If the player selects "Forfeit" by mistake, they can cancel the action before confirming.
2. **Network Disconnection** - If the player disconnects mid-forfeit, the system should process it automatically.

**Priority**: (**High**) Forfeiting is a core function in any chess game.

**When available**:
By end of demo 2

**Frequency of use**:
Occasional, particularly in losing positions.

**Channel to actor**:
Chess game interface.

**Secondary actors**:
- Server (records game results)

**Channel to secondary actors**:
- System logic updates the game state and player statistics.

**Open issues**:
1. Should there be a delay or confirmation to prevent accidental forfeits?
2. How should the forfeiting player’s statistics be updated?
