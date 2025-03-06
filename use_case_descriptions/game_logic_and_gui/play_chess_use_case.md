**Use case**: Play Chess

*NOTE: This is an abstract use case description for the game Chess. Hence, this description is more comprehensive 
than a simple use case.*

**Iteration**: 
1, last modification: March 5 by Sudan P.

**Primary Actor**: 
Player

**Goal in context**: 
Allow the player to play a game of chess.

**Preconditions**: 
Player must not be in a game already. An available opponent player must have been found via the server.

**Trigger**:
Player clicks on the *Play Game* button with Chess selected as the game of choice.

**Scenario**:
1. Player enters the game as the system displays the Chess game screen.
2. System disables any input while randomly choosing which player will go first. Depending on which player goes first, either step 3 or steps 4-8 follows.
3. If it is not the player's turn, player waits for their opponent to finish playing their turn. System disables any input from the player on the board.
4. If it is the player's turn, player is prompted to play by a message on screen ("Your turn!").
5. System enables input on the board.
6. Player clicks on the piece they would like to move.
7. System provides placement options depending on the piece, which the player selects from.
8. System places the player's piece on the board and displays the recently played piece.
9. System updates the board and switches the turn-over to the opponent. System also then disables any board input from player while the opponent plays.
10. Player continues to play the game as the system alternates between step 3 and steps 4-9.

**Post conditions**:
When the player has completed a game of chess, the system takes player to *Game Completed* screen and updates the player's statistics accordingly. 
Player is then able to go back to the main menu via a button.


**Exceptions**:
1. *INVALID_MOVE* - Player selects a position that their selected piece can't move to.
    - System alerts the player that that move cannot be permitted, and prompts them to pick another move.
2. *GAME_WON* - Player wins the game by meeting the win condition (the opponents king has been put into check with no legal escape).
    - System alerts the player that they have won the game, and displays the *Victory* screen. System updates the player's statistics accordingly.
3. *GAME_LOSS* - Player loses the game (i.e., the opponent wins the game).
    - System alerts the player that they have lost the game, and displays the *Loss* screen. System updates the player's statistics accordingly.


**Priority**: 
**Essential**. Chess is one of three main games that the system has for players to play.

**When available**:
First Iteration.

**Frequency of use**: 
Frequent. The game is played whenever a player selects Chess.

**Channel to actor**:
Player makes choices and moves using a mouse and/or a keyboard. Graphics from the system are presented to the customers via their device's screen.

**Secondary actors**:
Server.

**Channel to secondary actors**:
Network.

**Open issues**:
1. How long do players have to make a decision? Would the player forfeit their turn if they take too long to make a move?
2. If a stalemate where to occur, how would the system handle draws in the players statistics?
3. Should the game itself have a time limit? If the player's keep making moves that don't result in a win/loss, how long should the system let that last?


