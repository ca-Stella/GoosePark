**Use case**: Play Turn

**Iteration**: # 1, last modification: March 4 by Nicolas A.

**Primary Actor**:
Player

**Goal in context**:
Allow the player to take an action in the game.

**Preconditions**:
1. It is the player's turn.

**Trigger**:
Player clicked on a game button. 
1. The player was randomly selected to have the initial turn in the match.
2. the players turn just started.

**Scenario**:
1. It is the player's turn.
2. The player chooses to take an action in its turn (action: is based on the selected game).
3. Check for win condition.
4. End player's turn.

**Post conditions**:
Action is processed and the board is updated.

**Exceptions**:
None

**Priority**: High. This feature allows the interaction between the player and the game, without it the games are
unplayable.

**When available**:
First Iteration

**Frequency of use**:
Every turn of every match, in any game.

**Channel to actor**:
Mouse or keyboard to interact with game until a change has been made to a game board.

**Secondary actors**:
None.

**Channel to secondary actors**:
None.

**Open issues**:
1. if no action is taking is taken by the player, does he forfeit?

