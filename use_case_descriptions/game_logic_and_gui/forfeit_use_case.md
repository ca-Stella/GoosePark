**Use case**: Forfeit Game

**Iteration**: # 1

**Primary Actor**:
Player

**Goal in context**:
Player surrenders the match, ending the game immediately as if they had played out the game and lost.

**Preconditions**:
Player is currently in a match.

**Trigger**:
Player decides that they want to end the match immediately and lose. Player clicks on the *Forfeit* button.

**Scenario**:
1. Player selects the "Forfeit" button, indicated by a GUI button on the right side of the application. 
2. System confirms the player's decision with a prompt asking, "Are you sure?". 
3. Player presses "Yes" to confirm their choice. 
4. System sends the resulting game information (loss for the player who forfeited; win for the opponent) to the server.
5. Player is alerted about the result of the game and the game ends. 

**Post conditions**:
The match ends. System updates player's rating and game data, and takes them back to the home screen.

**Exceptions**:
1. *NO_CONFIRMATION* - When Player initially selects the "Forfeit" button, they are prompted to confirm their decision. If they select "No," they simply return to their game.

**Priority**: 
**Low**. 
The Forfeit use case is not necessary for the system to function. Without this function, matches would be played out normally and the system would experience no issues. It is simply a function to improve the quality of the games.

**When available**:
The 2nd iteration of the project. It will be very easy to implement.

**Frequency of use**:
Very infrequent. At most once a match.

**Channel to actor**:
A GUI button on the screen. The player clicks it once using their mouse. The system shows a warning, visually asking if the player is sure via pop-up. The player user their mouse to select the "Yes" button.

**Secondary actors**:
Server.

**Channel to secondary actors**:
Network.

**Open issues**:
1. How should the forfeit system be changed if we decide to allow players to increase their bets in game? Can the player forfeit in response to a raise?
2. How should the system inform the opponent when a player has forfeited?


