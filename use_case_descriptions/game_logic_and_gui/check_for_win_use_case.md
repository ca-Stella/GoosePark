**Use case**: Name of use case

**Iteration**: # 1

**Primary Actor**:
Player

**Goal in context**:
Check if the game has met an end game condition, and end the game instance if it has

**Preconditions**: 
There must be an ongoing game where an end condition has not been met prior to the last move made. 


**Trigger**:
A player has inputted their move in the game. 

**Scenario**:
1. A player plays their turn. 
2. System checks whether a game end condition (win, loss, or draw) has been met. 
3. If the game end condition has been met, system sends the game end condition to the server.
4. The game end condition is sent to the server and processed to update players' game data. 
5. Players are alerted about their game result. 

**Post conditions**:
The board has been checked for win conditions and knows whether the game has ended or not

**Exceptions**:
1. ILLEGAL_GAME_STATE - If the board game has resulted in an illegal game state after a player's move, then it cannot be
checked for a win. System will alert the player to resolve the illegal game state (e.g., input a different move, contact administrators, etc.). 


**Priority**: High.
This feature is required to reach a conclusion to the game but not required to play.

**When available**: Second Iteration

**Frequency of use**:
Often, it happens everytime a players turn has concluded

**Channel to actor**:
The client runs the checks for win conditions

**Secondary actors**:
Server.

**Channel to secondary actors**:
Network. 

**Open issues**:
None


