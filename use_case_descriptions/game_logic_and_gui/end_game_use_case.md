**Use case**: End Game

**Iteration**: 1

**Primary Actor**:
Server.

**Goal in context**:
Stop the game from being played.

**Preconditions**:
Player must be in a game.

**Trigger**:
A player wins/loses/ties the game, or a player decides to voluntarily lose the game.

**Scenario**:
1. If player decides to "forfeit" follow steps 4-6, if not continue.
2. A player makes a move that results in a win, loss, or a draw.
3. The system updates the board.
4. All actions are withheld from each player, no further moves can be made.
5. The system notifies each player of their current game status by displaying a corresponding win, loss, or draw screen.
6. Displays of the game are closed and players are sent back to the game selection screen.

**Post conditions**:
The game ends. System updates player's rating and game data, and takes them back to the game selection screen.

**Exceptions**:
1. *ERROR_OCCURED* – An error occurred while attempting to end the game (e.g., system failure, server crash).
   - System alerts the player of an unexpected error preventing the game from ending, and offers the player the option to retry or contact support.
2. *PLAYER_DISCONNECTED* – A player disconnects before the game ends, either due to network issues or quitting the game.
   - System notifies the remaining player(s) that a player has disconnected and may either end the game early or prompt for a reconnection.

**Priority**:
**Essential**. When a game is played is must eventually come to an end.

**When available**:
First iteration.

**Frequency of use**:
Frequent. When ever a game is completed the game must end, which is everytime a game is played.

**Channel to actor**:
Game logic will send request to server to end the game.

**Secondary actors**:
Player.

**Channel to secondary actors**:
Server will send game status to the players' client.

**Open issues**:
1. If a game never results in a win/loss/draw will the game time out and end?