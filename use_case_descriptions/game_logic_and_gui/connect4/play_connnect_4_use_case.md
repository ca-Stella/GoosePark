**Use case**: Play Connect-4

*NOTE: This is an abstract use case description for the game Connect 4. Hence, this description is more comprehensive than a simple use case.*

**Iteration**: 1, last modification: 4 by Nicolas A.

**Primary Actor**:
Player.

**Goal in context**:
Allow the player to play a game of Connect 4.

**Preconditions**:
Player must not be in a game already. An available opponent player must have been found via the server. 

**Trigger**:
Player clicks on the *Play Game* button with Connect 4 selected as the game of choice. 

**Scenario**:
1. Player enters the game as the system displays the Connect 4 game screen.
2. System disables any input while randomly choosing which player will go first. Depending on which player goes first, either step 3 or steps 4-7 follows.
3. If it is not the player's turn, player waits for their opponent to finish playing their turn. System disables any input from the player on the board. </li>
4. If it is the player's turn, player is prompted to play by a message on screen ("Your turn!").
5. System enables input on the board. 
6. Player clicks on the column they would like to place their piece on. 
7. System places the player's piece on the tile and displays the recently played piece.
8. System updates the board and switches the turn over to the opponent. System also then disables any board input from player while the opponent plays. 
9. Player continues to play the game as the system alternates between step 3 and steps 4-8.

**Post conditions**: 
When the player has completed a game of connect 4, the system takes player to *Game Completed* screen and updates the player's statistics accordingly. Player is then able to go back to the main menu via a button. 

**Exceptions**:
1. *COL_FULL* - Player selects a column that does not have any empty slots. 
   - System alerts the player that the column cannot be selected, and prompts them to pick another column. 
2. *GAME_WON* - Player wins the game by meeting the win condition (4 tiles are selected by the player horizontally, vertically or diagonally).
   - System alerts the player that they have won the game, and displays the *Victory* screen. System updates the player's statistics accordingly.   
3. *GAME_LOSS* - Player loses the game (i.e., the opponent wins the game).
   - System alerts the player that they have lost the game, and displays the *Loss* screen. System updates the player's statistics accordingly.

**Priority**: 
**Essential**. Connect 4 is one of three main games that the system has for players to play.

**When available**: 
When the player has logged in to the system and has entered the *Select Game* screen. 

**Frequency of use**: 
Frequent. The game is played whenever a player clicks on play game for Connect 4. 

**Channel to actor**:
Player makes choices and moves using a mouse and/or a keyboard. Graphics from the system are presented to the customers via their device's screen. 

**Secondary actors**: Server.

**Channel to secondary actors**: !!!!!!!!! NOT SURE. ASK KNATHAN?? !!!!!!!!!

**Open issues**:
1. Determine if animations are viable with javafx.
2. Should there be a time limit on how long a player's turn is? How long should the system wait before reminding the player that it is their turn? 



