**Use case**: Update Board

**Iteration**: # 1, last modification: March 5 by Haley Bedford

**Primary Actor**:
Server.

**Goal in context**:
Ensure that game board accurately reflects the player move after each turn.

**Preconditions**:
A player must have made a valid move. 
Server is connected and active.

**Trigger**:
A player completes a valid turn and game logic determines a board update is required.

**Scenario**:
1. A player makes a move.
2. Game logic processes move and validates it.
3. System determines the board state needs updating.
4. Server receives request to update the board.
5. The server processes request and updates game state.
6. Updated board is sent to all players.
7. The game continues based on updated board state.

**Post conditions**:
The board reflects the most recent move accurately.
Game state is consistent for both players.

**Exceptions**:
1. Invalid_Move - If move was invalid the game prompts the player for another move.

**Priority**:
Essential. Need this function in order for the game to be played. Will not function properly without updating the board.

**When available**:
First Iteration.  

**Frequency of use**:
Everytime a player makes a move.

**Channel to actor**:
Game logic will send request to server to update board.

**Secondary actors**:
Player.

**Channel to secondary actors**:
Server will send updated board state to player's game client.

**Open issues**:
1. How will cases where the board is updated incorrectly be handled? Should there be a refresh button or manual intervention?
2. What happens if the board update fails due to a server crash? Will players be able to reconnect and continue?  


