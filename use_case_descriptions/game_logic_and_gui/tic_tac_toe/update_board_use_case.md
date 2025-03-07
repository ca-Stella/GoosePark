**Use case**: Update Board

**Iteration**: 1, last modification: March 4 by Dhruv

**Primary Actor**:
Server

**Goal in context**:
Updates board on the server and on the opponent's client.

**Preconditions**:
The game has not ended and a player or the opponent can make a move.

**Trigger**:
The player or opponent has made a move

**Scenario**:
1. The player or the opponent makes a move.
2. It updates the board on their client and sends the move to the server.
3. The server then sends the move to the other player's client.
4. Their client updates the board on their device.

**Post conditions**:
The player and the opponent's board updates to show the move no matter whose turn was it.

**Exceptions**:
1. *GAME_ENDED*: When the game has already ended, there is nothing to update.
2. *BOARD_ALREADY_UPDATED*: When the game tried to update an already updated board.

**Priority**: Essential. This is needed for the game to be playable and required to make it multiplayer.

**When available**:
As soon as the game starts and the first move has been made.

**Frequency of use**:
On each turn.

**Channel to actor**:
Client

**Secondary actors**: 
None

**Channel to secondary actors**:
None

**Open issues**:
1. How is the server going to update board on the other player's client?