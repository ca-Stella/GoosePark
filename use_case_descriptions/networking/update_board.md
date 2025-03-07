**Use case**: Updating the board for a game

**Iteration**:  03, last modification: March 5th 2025 by Adekorede Odebode

**Primary Actor**: The client.

**Goal in context**: The goal is to make sure that the players move updates on their screen and the opponents screen.

**Preconditions**:
1. The player must have an account and must be logged in.
2. The player must be in an ongoing game.
3. The player makes a valid move. 
4. The client move and the opponent must be synchronized.

**Trigger**:
The use case is triggered when a player makes a valid move on the board.

**Scenario**:
1. The client(player who made the move) sends the new state of the board to the server.
2. The server sends the opponent the updated state of the board.
3. if the game is ongoing,the next player is prompted to make their move.

**Post conditions**: Both players have their boards synchronized, reflecting the move made.

**Exceptions**:
1. If the player's internet disconnects the game server won't be able to update their move immediately.
2. If the server is down moves will not be updated.
3. If the player makes an invalid move

**Priority**: **Essential** - This is essential because players must be able to see that the move that they have made has been updated and their opponent can see the updated moves.

**When available**:
Available as soon as a new game starts.

**Frequency of use**:
This use case occurs with every move made by a player in an ongoing game.

**Channel to actor**:
Through the game system graphical user interface (GUI).

**Secondary actors**:
Server: Sends updated game state.
Opponent's client: Receives updates about the players moves.

**Channel to secondary actors**: The network connection allows messages to be sent from the moving player to the server and then to their opponent.

**Open issues**:
1. What should happen if the player disconnect mid-move?
2. What happens if both players move simultaneously?
