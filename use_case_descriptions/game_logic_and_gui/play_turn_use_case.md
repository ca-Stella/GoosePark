**Use case**: Play Turn

**Iteration**: # 1

**Primary Actor**:
Player

**Goal in context**:
Allow the player to take an action in the game during their turn.

**Preconditions**:
Player is in a game, and it is the player's turn.

**Trigger**:
Player is in a game and either:
1. The player was randomly selected to have the initial turn in the match.
2. The player's opponent's turn ended without meeting the end condition, and the player's turn just started.

**Scenario**:
1. Player is alerted that it is their turn via text on screen. 
2. Player chooses to take an action (action: is based on the selected game).
3. System validates and processes the player's move and checks whether any of the game end conditions (win, loss, or draw) have been met.
4. Player's turn ends. 

**Post conditions**:
Action is processed and the board is updated. 

**Exceptions**:
1. INVALID_ACTION - If the player's move is invalid (e.g., moving a piece to an occupied space), then the system will alert the player to make a valid move.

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

