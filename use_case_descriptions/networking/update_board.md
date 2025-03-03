**Use case**: Updating the board for a game

**Iteration**:  01, last modification: March 3rd 2025 by *Adekorede Odebode*

**Primary Actor**: *A player*

**Goal in context**:*The goal is to make sure that the players move updates on their screen and the opponents screen*

**Preconditions**:
(1) The player must have an account and must be logged in
(2) The player must be in an ongoing game 


**Trigger**:
*The use case is triggered when a player makes a move on the board*

**Scenario**:
1- The player logs into their account
2- The player navigates to the game they want to play
3- The player makes there first move
4- The server updates the position of the player of the board
5- The server also waits for 

**Post conditions**: Each of the player's moves are updated throughout the game

**Exceptions**:
1- If the player's internet disconnects the game server won't be able to update their move immediately
2- If the server is down moves will not be updated

**Priority**: **Essential**
This is essential because players must be able to see that the move that they have made has been updated and their opponent can see the updated moves

**When available**:
Available as soon as a new game starts

**Frequency of use**:
This use case occurs with every move made by a player in an ongoing game

**Channel to actor**:
*Through the game system graphical user interface (GUI)*

**Secondary actors**:
Opponent Player : Receives updates about the players moves
Server : Sends updated game status

**Channel to secondary actors**:
The server will serve has a liase between the player and their opponent

**Open issues**:
1- What should happen if the player disconnect mid-move
2- What happens if both players move simultaneously 
