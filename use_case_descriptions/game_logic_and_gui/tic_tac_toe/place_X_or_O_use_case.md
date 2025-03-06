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
1. *INVALID_TURN* - Player may try to place their piece when it is not their turn. A message will be displayed, informing the player that it is not their turn.
No changes to the board will be made.
2. *INVALID_MOVE* - If the player tries to place their piece on the tile that is already occupied, the system will alert the player to make a different move.

**Priority**: **Essential**. This is the only way for players to place a piece.
Without this use case, the game can not be played.

**When available**: First iteration

**Frequency of use**: Very High

**Channel to actor**: With the GUI of the game. Player can place their piece using their mouse and clicking on the tile they would like to select. 

**Secondary actors**: None

**Channel to secondary actors**: None

**Open issues**: 
1. Should there be other ways for inputting player's moves? Should keyboard input be supported? 
2. Should there be a time limit for players to make their move? 