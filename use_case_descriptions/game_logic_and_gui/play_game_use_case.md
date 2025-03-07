**Use case**: Play Game

**Iteration**:
1

**Primary Actor**:
Player

**Goal in context**:
Allow the player to play a game of their choosing.

**Preconditions**:
Player must not be in a game already. 
An available opponent player must have been found via the server.

**Trigger**:
Player clicks on the *Play Game* button with their game of choice selected.

**Scenario**:
1. Player logs into their account.
2. Player navigates to select their game of choice.
3. The systems then matches the player with an opponent.

**Post conditions**:
When the player has completed a game, the system takes player to a *Game Completed* screen and updates the player's statistics accordingly.
The player is then able to go back to the main menu via a button.

**Exceptions**:
1. *MATCH_NOT_FOUND* - There is no other players playing the game chosen.
    - System alerts the player that there was no match found.
2. *GAME_WON* - Player wins the game by meeting the win condition of the selected game.
    - System alerts the player that they have won the game, and displays the *Victory* screen. System updates the player's statistics accordingly.
3. *GAME_LOSS* - Player loses the game.
    - System alerts the player that they have lost the game, and displays the *Loss* screen. System updates the player's statistics accordingly.


**Priority**:
**Essential**. Playing any game is the main feature of the online multiplayer board game platform.

**When available**:
First Iteration.

**Frequency of use**:
Frequent. Any time a player chooses to play one of the three available games.

**Channel to actor**:
Selects a game using a mouse and/or a keyboard. Graphics from the system are presented to the customers via their device's screen.

**Secondary actors**:
Server.

**Channel to secondary actors**:
Request from client to server.

**Open issues**:
1. How will the players go about selecting a game to play?
2. What would happen if a player selects more than one game?

