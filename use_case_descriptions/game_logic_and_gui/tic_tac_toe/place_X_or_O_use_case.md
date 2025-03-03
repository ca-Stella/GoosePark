**Use case**: Place X or O

**Iteration**: 1 [*VERSION NUMBER*], last modification: March 2 by *Dhruv*

**Primary Actor**:
Player

**Goal in context**:
Places a piece on the 3x3 tic-tac-toe grid.

**Preconditions**:
It must be the player's turn. 

**Trigger**:
Player decides to make that move. Done by player's click on the grid.

**Scenario**:
1. The player starts the game or the opponent finished their turn and played a piece.
2. The player selects the tile they want to place O or X on.
3. The player clicks on the tile.

**Post conditions**:
A piece will be placed in the GUI and the grid in the code.

**Exceptions**:
1. *NOT_YOUR_TURN* - A message will be displayed, informing the player that it is not their turn.
No changes to the board will be made.

**Priority**: (**Essential**). This is the only way for players to place a piece.
Without this use case, the game can not be played.

**When available**: When the player starts the game or the opponent ends their turn.

**Frequency of use**: Very High

**Channel to actor**: With the GUI of the game.

**Secondary actors**: None

**Channel to secondary actors**: None

**Open issues**: 
1. If we decide to add power-ups to the game, this use case might not be the only way to play pieces on board.